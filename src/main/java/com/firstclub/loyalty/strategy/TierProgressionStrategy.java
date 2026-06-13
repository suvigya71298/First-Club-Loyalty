package com.firstclub.loyalty.strategy;

import com.firstclub.loyalty.dto.UserActivityDTO;
import com.firstclub.loyalty.model.MembershipTier;

import java.util.List;
import java.util.Optional;

public interface TierProgressionStrategy {
    Optional<MembershipTier> evaluateTier(UserActivityDTO activity, List<MembershipTier> allTiers);
}
