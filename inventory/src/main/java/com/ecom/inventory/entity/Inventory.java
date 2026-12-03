package com.ecom.inventory.entity;

import java.time.Clock;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Inventory
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String productName;

    @Column 
    private String productDescription;

    @Column
    @NotNull(message = "Product SKU is mandatory")
    private String productSku;

    @Column
    @ColumnDefault("1")
    @Builder.Default
    private int stockRemaining = 1;

    @Column
    @Builder.Default
    private LocalDateTime createdOn = LocalDateTime.now(Clock.systemUTC());
}
