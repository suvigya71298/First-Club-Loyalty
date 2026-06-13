package com.firstclub.loyalty.controller;

import com.firstclub.loyalty.dto.SubscriptionRequest;
import com.firstclub.loyalty.dto.UserActivityDTO;
import com.firstclub.loyalty.model.MembershipPlan;
import com.firstclub.loyalty.model.MembershipTier;
import com.firstclub.loyalty.model.Subscription;
import com.firstclub.loyalty.service.MembershipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membership")
public class MembershipController {

    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @GetMapping("/plans")
    public List<MembershipPlan> getPlans() {
        return membershipService.getAllPlans();
    }

    @GetMapping("/tiers")
    public List<MembershipTier> getTiers() {
        return membershipService.getAllTiers();
    }

    @PostMapping("/subscribe")
    public ResponseEntity<Subscription> subscribe(@RequestBody SubscriptionRequest request) {
        return ResponseEntity.ok(membershipService.subscribe(request));
    }

    @GetMapping("/status/{userId}")
    public ResponseEntity<Subscription> getStatus(@PathVariable Long userId) {
        return membershipService.getCurrentSubscription(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/upgrade-downgrade/{userId}")
    public ResponseEntity<Subscription> upgradeDowngrade(@PathVariable Long userId, @RequestParam Long tierId) {
        return ResponseEntity.ok(membershipService.upgradeDowngradeTier(userId, tierId));
    }

    @PostMapping("/cancel/{userId}")
    public ResponseEntity<Void> cancel(@PathVariable Long userId) {
        membershipService.cancelSubscription(userId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/activity")
    public ResponseEntity<Subscription> processActivity(@RequestBody UserActivityDTO activity) {
        return ResponseEntity.ok(membershipService.processUserActivity(activity));
    }
}
