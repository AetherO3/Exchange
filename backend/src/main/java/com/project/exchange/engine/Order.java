package com.project.exchange.engine;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Order {

    private final Long orderId;
    private final Long userId;
    private final Side orderSide;
    private final long orderPrice;
    private final long orderQuantity;
    private final long remainingOrderQuantity;
    private final long timestamp;
}
