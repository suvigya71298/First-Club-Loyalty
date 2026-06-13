package com.firstclub.loyalty.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tier_criteria")
public class TierCriteria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "min_orders")
    private Integer minOrders;

    @Column(name = "min_total_value")
    private BigDecimal minTotalValue;

    @Column(name = "required_cohort")
    private String requiredCohort;

    public TierCriteria(Integer minOrders, BigDecimal minTotalValue, String requiredCohort) {
        this.minOrders = minOrders;
        this.minTotalValue = minTotalValue;
        this.requiredCohort = requiredCohort;
    }
}
