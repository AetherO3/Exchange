package com.project.exchange.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "trades")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TradeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tradeId;

    @Column(nullable = false)
    private Long buyOrderId;

    @Column(nullable = false)
    private Long sellOrderId;

    @Column(nullable = false)
    @Positive
    private long price;

    @Column(nullable = false)
    @Positive
    private long quantity;

    @Column(nullable = false)
    private Instant executedAt;

}
