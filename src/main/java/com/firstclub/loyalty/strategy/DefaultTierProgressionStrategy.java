package com.firstclub.loyalty.strategy;

import com.firstclub.loyalty.dto.UserActivityDTO;
import com.firstclub.loyalty.model.MembershipTier;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component
public class DefaultTierProgressionStrategy implements TierProgressionStrategy {

    @Override
    public Optional<MembershipTier> evaluateTier(UserActivityDTO activity, List<MembershipTier> allTiers) {
        // Sort tiers by rank descending to find the highest qualified tier
        List<MembershipTier> sortedTiers = allTiers.stream()
                .sorted(Comparator.comparing(MembershipTier::getRank).reversed())
                .toList();

        for (MembershipTier tier : sortedTiers) {
            if (isQualified(activity, tier)) {
                return Optional.of(tier);
            }
        }
        return Optional.empty();
    }

    private boolean isQualified(UserActivityDTO activity, MembershipTier tier) {
        if (tier.getCriteria() == null) {
            return false;
        }

        var criteria = tier.getCriteria();

        boolean qualifiedByOrders = criteria.getMinOrders() != null && activity.orderCount() >= criteria.getMinOrders();
        boolean qualifiedByValue = criteria.getMinTotalValue() != null && activity.totalOrderValue().compareTo(criteria.getMinTotalValue()) >= 0;
        boolean qualifiedByCohort = criteria.getRequiredCohort() != null && criteria.getRequiredCohort().equalsIgnoreCase(activity.cohort());

        // For flexibility, we can treat these as OR conditions or AND. 
        // Based on original logic:
        // Platinum: > 20 orders OR > 5000 value OR cohort 'VIP'
        // Gold: > 10 orders OR > 2000 value
        // Silver: > 0 orders
        
        // It seems the original logic used OR for multi-criteria tiers.
        
        return qualifiedByOrders || qualifiedByValue || qualifiedByCohort;
    }
}
