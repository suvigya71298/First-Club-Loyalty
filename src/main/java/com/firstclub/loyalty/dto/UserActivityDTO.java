package com.firstclub.loyalty.dto;

import java.math.BigDecimal;

public record UserActivityDTO(
    Long userId,
    Integer orderCount,
    BigDecimal totalOrderValue,
    String cohort
) {}
