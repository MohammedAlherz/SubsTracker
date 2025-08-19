package com.example.substracker.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class AiSubscriptionAlternatives {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Subscription name cannot be empty")
    @Size(min = 2, max = 100, message = "Subscription name must be between 2 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String alternativeServiceName;

    @NotNull(message = "Alternative price cannot be null")
    @Column(columnDefinition = "double not null")
    private Double alternativePrice;

    @NotEmpty(message = "Alternative billing period cannot be empty")
    @Size(min = 2, max = 10, message = "Alternative billing period must be between 2 and 10 characters")
    @Pattern(regexp = "^(monthly|3months|6months|yearly)$", message = "Alternative billing period must be one of: monthly, 3months, 6months, yearly")
    @Column(columnDefinition = "varchar(10) not null")
    private String alternativeBillingPeriod;

    @NotEmpty(message = "Recommendation reason cannot be empty")
    @Size(min = 5, max = 255, message = "Recommendation reason must be between 5 and 255 characters")
    @Column(columnDefinition = "varchar(255) not null")
    private String recommendationReason;

    @NotNull(message = "Potential monthly savings cannot be null")
    @Column(columnDefinition = "double not null")
    private Double potentialMonthlySavings;

    @CreationTimestamp
    private LocalDate createdAt;
}
