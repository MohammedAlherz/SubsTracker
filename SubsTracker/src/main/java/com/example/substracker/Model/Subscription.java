package com.example.substracker.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "category IN ('digital', 'service')")
@Check(constraints = "billingPeriod IN ('monthly', '3months', '6months', 'yearly')")
@Check(constraints = "status IN ('active', 'expired')")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Subscription name cannot be empty")
    @Size(min = 2, max = 100, message = "Subscription name must be between 2 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String subscriptionName;

    @NotEmpty(message = "Category cannot be empty")
    @Pattern(regexp = "^(digital|service)$", message = "Category must be either 'digital' or 'service'")
    @Column(columnDefinition = "varchar(10) not null")
    private String category;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be a positive number")
    @Column(columnDefinition = "double not null")
    private Double price;

    @NotEmpty(message = "Billing period cannot be empty")
    @Pattern(regexp = "^(monthly|3months|6months|yearly)$", message = "Billing period must be one of: monthly, 3months, 6months, yearly")
    @Column(columnDefinition = "varchar(10) not null")
    private String billingPeriod;

    @NotEmpty(message = "Status cannot be empty")
    @Pattern(regexp = "^(active|expired)$", message = "Status must be either 'active' or 'expired'")
    @Column(columnDefinition = "varchar(10) not null")
    private String status;

    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 5, max = 255, message = "Description must be between 5 and 255 characters")
    @Column(columnDefinition = "varchar(255) not null")
    private String description;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
