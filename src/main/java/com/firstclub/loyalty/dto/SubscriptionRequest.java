package com.firstclub.loyalty.dto;

public record SubscriptionRequest(
    Long userId,
    Long planId,
    Long tierId
) {}
