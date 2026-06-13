package com.firstclub.loyalty.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "tier_benefits", indexes = {
    @Index(name = "idx_benefit_tier_id", columnList = "tier_id")
})
public class TierBenefit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String benefitType; // e.g., DISCOUNT, DELIVERY, SUPPORT

    @Column(nullable = false)
    private String benefitValue; // e.g., 10%, FREE, PRIORITY

    @Column(name = "tier_id")
    private Long tierId;

    public TierBenefit(String benefitType, String benefitValue) {
        this.benefitType = benefitType;
        this.benefitValue = benefitValue;
    }
}
