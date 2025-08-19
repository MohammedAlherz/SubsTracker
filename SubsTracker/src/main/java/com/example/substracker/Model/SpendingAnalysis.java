package com.example.substracker.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class SpendingAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer spendingAnalysisId;

    @NotNull(message = "Digital total is required")
    @Column(columnDefinition = "double not null")
    private Double digitalSubscriptionsTotalPrice;

    @NotNull(message = "Service total is required")
    @Column(columnDefinition = "double not null")
    private Double serviceSubscriptionsTotalPrice;

    @NotNull(message = "Total spending is required")
    @Column(columnDefinition = "double not null")
    private Double totalSpendingPrice;

    @NotNull(message = "Average subscription cost is required")
    @Column(columnDefinition = "double not null")
    private Double averageSubscriptionCost;

    @NotNull(message = "Spending to income ratio is required")
    @Column(columnDefinition = "double not null")
    private Double spendingToIncomeRatio;

    @NotNull(message = "Total subscriptions count is required")
    @Column(columnDefinition = "int not null")
    private Integer totalSubscriptionsCount;

    @NotNull(message = "Digital subscriptions count is required")
    @Column(columnDefinition = "int not null")
    private Integer digitalSubscriptionsCount;

    @NotNull(message = "Service subscriptions count is required")
    @Column(columnDefinition = "int not null")
    private Integer serviceSubscriptionsCount;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;



    // TODO: Relation: One-to-One with User
}