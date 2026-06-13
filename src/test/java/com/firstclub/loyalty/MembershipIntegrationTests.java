package com.firstclub.loyalty;

import com.firstclub.loyalty.dto.SubscriptionRequest;
import com.firstclub.loyalty.dto.UserActivityDTO;
import com.firstclub.loyalty.model.MembershipPlan;
import com.firstclub.loyalty.model.MembershipTier;
import com.firstclub.loyalty.model.Subscription;
import com.firstclub.loyalty.service.MembershipService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class MembershipIntegrationTests {

    @Autowired
    private MembershipService membershipService;

    @Test
    void testMembershipFlow() {
        // 1. Get Plans
        List<MembershipPlan> plans = membershipService.getAllPlans();
        assertThat(plans).isNotEmpty();
        Long planId = plans.get(0).getId();

        // 2. Get Tiers
        List<MembershipTier> tiers = membershipService.getAllTiers();
        assertThat(tiers).isNotEmpty();
        Long silverTierId = -1L;
        for (MembershipTier tier : tiers) {
            if ("SILVER".equals(tier.getName())) silverTierId = tier.getId();
        }

        // 3. Subscribe
        SubscriptionRequest subReq = new SubscriptionRequest(123L, planId, silverTierId);
        Subscription subscription = membershipService.subscribe(subReq);
        assertThat(subscription.getTier().getName()).isEqualTo("SILVER");

        // 4. Check Status
        Optional<Subscription> status = membershipService.getCurrentSubscription(123L);
        assertThat(status).isPresent();
        assertThat(status.get().isActive()).isTrue();

        // 5. Process Activity (Upgrade to Gold)
        UserActivityDTO activity = new UserActivityDTO(123L, 15, new BigDecimal("2500"), "REGULAR");
        Subscription upgraded = membershipService.processUserActivity(activity);
        assertThat(upgraded.getTier().getName()).isEqualTo("GOLD");

        // 6. Manual Upgrade to Platinum
        Long platinumTierId = -1L;
        for (MembershipTier tier : tiers) {
            if ("PLATINUM".equals(tier.getName())) platinumTierId = tier.getId();
        }
        Subscription platinum = membershipService.upgradeDowngradeTier(123L, platinumTierId);
        assertThat(platinum.getTier().getName()).isEqualTo("PLATINUM");

        // 7. Cancel
        membershipService.cancelSubscription(123L);
        Optional<Subscription> cancelledStatus = membershipService.getCurrentSubscription(123L);
        assertThat(cancelledStatus).isEmpty();
    }
}
