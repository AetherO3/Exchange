package com.project.exchange.engine;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Order {

    private final Long orderId;
    private final Long userId;
    private final Side orderSide;
    private final double orderPrice;
    private final double orderQuantity;
    private double remainingOrderQuantity;
    private final long timestamp;
}
