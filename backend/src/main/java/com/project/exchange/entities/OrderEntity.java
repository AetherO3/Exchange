package com.project.exchange.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.Instant;

import com.project.exchange.engine.Side;
import com.project.exchange.engine.OrderStatus;

@Entity
@Table(name = "orders")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    @Column(nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Side side;

    @Column(nullable = false)
    @Positive
    private long price;

    @Column(nullable = false)
    @Positive
    private long quantity;

    @Setter
    private long remainingQuantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Setter
    private OrderStatus status;

    @Column(nullable = false)
    private Instant createdAt;

    private Long replacesOrderId;

}
