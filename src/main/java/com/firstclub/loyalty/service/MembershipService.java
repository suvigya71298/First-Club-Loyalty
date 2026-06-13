package com.firstclub.loyalty.service;

import com.firstclub.loyalty.dto.SubscriptionRequest;
import com.firstclub.loyalty.model.*;
import com.firstclub.loyalty.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {

    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final com.firstclub.loyalty.strategy.TierProgressionStrategy progressionStrategy;

    public MembershipService(MembershipPlanRepository planRepository,
                             MembershipTierRepository tierRepository,
                             SubscriptionRepository subscriptionRepository,
                             com.firstclub.loyalty.strategy.TierProgressionStrategy progressionStrategy) {
        this.planRepository = planRepository;
        this.tierRepository = tierRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.progressionStrategy = progressionStrategy;
    }

    @Transactional
    public Subscription processUserActivity(com.firstclub.loyalty.dto.UserActivityDTO activity) {
        Subscription current = subscriptionRepository.findByUserIdAndActiveTrue(activity.userId())
                .orElseThrow(() -> new RuntimeException("No active subscription found"));

        List<MembershipTier> allTiers = tierRepository.findAll();
        progressionStrategy.evaluateTier(activity, allTiers).ifPresent(newTier -> {
            if (!newTier.equals(current.getTier())) {
                current.setTier(newTier);
                subscriptionRepository.save(current);
            }
        });

        return current;
    }

    public List<MembershipPlan> getAllPlans() {
        return planRepository.findAll();
    }

    public List<MembershipTier> getAllTiers() {
        return tierRepository.findAll();
    }

    public Optional<Subscription> getCurrentSubscription(Long userId) {
        return subscriptionRepository.findByUserIdAndActiveTrue(userId);
    }

    @Transactional
    public Subscription subscribe(SubscriptionRequest request) {
        // Deactivate existing subscription if any
        subscriptionRepository.findByUserIdAndActiveTrue(request.userId())
                .ifPresent(s -> {
                    s.setActive(false);
                    subscriptionRepository.save(s);
                });

        MembershipPlan plan = planRepository.findById(request.planId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));
        MembershipTier tier = tierRepository.findById(request.tierId())
                .orElseThrow(() -> new RuntimeException("Tier not found"));

        Subscription subscription = new Subscription();
        subscription.setUserId(request.userId());
        subscription.setPlan(plan);
        subscription.setTier(tier);
        subscription.setStartDate(LocalDateTime.now());
        subscription.setExpiryDate(calculateExpiry(plan.getDuration()));
        subscription.setActive(true);

        return subscriptionRepository.save(subscription);
    }

    @Transactional
    public Subscription upgradeDowngradeTier(Long userId, Long newTierId) {
        Subscription current = subscriptionRepository.findByUserIdAndActiveTrue(userId)
                .orElseThrow(() -> new RuntimeException("No active subscription found"));

        MembershipTier newTier = tierRepository.findById(newTierId)
                .orElseThrow(() -> new RuntimeException("Tier not found"));

        current.setTier(newTier);
        return subscriptionRepository.save(current);
    }

    @Transactional
    public void cancelSubscription(Long userId) {
        subscriptionRepository.findByUserIdAndActiveTrue(userId)
                .ifPresent(s -> {
                    s.setActive(false);
                    subscriptionRepository.save(s);
                });
    }

    private LocalDateTime calculateExpiry(PlanDuration duration) {
        return switch (duration) {
            case MONTHLY -> LocalDateTime.now().plusMonths(1);
            case QUARTERLY -> LocalDateTime.now().plusMonths(3);
            case YEARLY -> LocalDateTime.now().plusYears(1);
        };
    }
}
