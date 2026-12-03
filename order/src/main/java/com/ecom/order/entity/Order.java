package com.ecom.order.entity;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.ColumnDefault;

import com.ecom.order.enums.OrderStatuses;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name = "orders")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @Builder.Default
    private String orderNumber = "ORD-" + UUID.randomUUID().toString();

    @Column
    private Long orderedBy;

    @Column
    @Builder.Default
    private LocalDateTime orderedOn = LocalDateTime.now(Clock.systemUTC());

    @Column
    @ColumnDefault("0")
    @Builder.Default
    private int status = OrderStatuses.returnStatus("PENDING");
}
