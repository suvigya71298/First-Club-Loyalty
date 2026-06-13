package com.firstclub.loyalty.service;

import com.firstclub.loyalty.model.*;
import com.firstclub.loyalty.repository.MembershipPlanRepository;
import com.firstclub.loyalty.repository.MembershipTierRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DataInitializationService {

    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;

    public DataInitializationService(MembershipPlanRepository planRepository, MembershipTierRepository tierRepository) {
        this.planRepository = planRepository;
        this.tierRepository = tierRepository;
    }

    @PostConstruct
    public void init() {
        if (planRepository.count() == 0) {
            planRepository.saveAll(List.of(
                new MembershipPlan("Monthly Basic", PlanDuration.MONTHLY, new BigDecimal("10.00")),
                new MembershipPlan("Quarterly Pro", PlanDuration.QUARTERLY, new BigDecimal("25.00")),
                new MembershipPlan("Yearly Elite", PlanDuration.YEARLY, new BigDecimal("80.00"))
            ));
        }

        if (tierRepository.count() == 0) {
            MembershipTier silver = new MembershipTier("SILVER", 1);
            silver.getBenefits().add(new TierBenefit("DELIVERY", "FREE on > 500"));
            silver.getBenefits().add(new TierBenefit("DISCOUNT", "5%"));
            silver.setCriteria(new TierCriteria(0, BigDecimal.ZERO, null));

            MembershipTier gold = new MembershipTier("GOLD", 2);
            gold.getBenefits().add(new TierBenefit("DELIVERY", "FREE"));
            gold.getBenefits().add(new TierBenefit("DISCOUNT", "10%"));
            gold.getBenefits().add(new TierBenefit("DEALS", "EARLY ACCESS"));
            gold.setCriteria(new TierCriteria(10, new BigDecimal("2000"), null));

            MembershipTier platinum = new MembershipTier("PLATINUM", 3);
            platinum.getBenefits().add(new TierBenefit("DELIVERY", "FREE PRIORITY"));
            platinum.getBenefits().add(new TierBenefit("DISCOUNT", "15%"));
            platinum.getBenefits().add(new TierBenefit("DEALS", "EXCLUSIVE"));
            platinum.getBenefits().add(new TierBenefit("SUPPORT", "PRIORITY"));
            platinum.setCriteria(new TierCriteria(20, new BigDecimal("5000"), "VIP"));

            tierRepository.saveAll(List.of(silver, gold, platinum));
        }
    }
}
