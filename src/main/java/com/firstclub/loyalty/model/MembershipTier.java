package com.firstclub.loyalty.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "membership_tiers", indexes = {
    @Index(name = "idx_tier_name", columnList = "name"),
    @Index(name = "idx_tier_rank", columnList = "rank")
})
public class MembershipTier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // SILVER, GOLD, PLATINUM

    @Column(nullable = false)
    private Integer rank; // To determine upgrade/downgrade order

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    @JoinColumn(name = "tier_id")
    private List<TierBenefit> benefits = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    @JoinColumn(name = "tier_id", referencedColumnName = "id")
    private TierCriteria criteria;

    public MembershipTier(String name, Integer rank) {
        this.name = name;
        this.rank = rank;
    }
}
