package com.project.exchange.engine;

import lombok.Getter;

@Getter
public class Order {

    private final long orderId;
    private final long userId;
    private final Side orderSide;
    private final long orderPrice;
    private final long orderQuantity;
    private long remainingOrderQuantity;
    private final long timestamp;
    private OrderStatus status;

    public Order(long orderId, long userId, Side orderSide, long orderPrice, long orderQuantity, long timestamp){
        this.orderId = orderId;
        this.userId = userId;
        this.orderSide = orderSide;
        this.orderPrice = orderPrice;
        this.orderQuantity = orderQuantity;
        this.timestamp = timestamp;
        this.remainingOrderQuantity = orderQuantity;
        this.status = OrderStatus.OPEN;
    }

    public void fill(long quantity){
        if(quantity <= 0 || quantity > remainingOrderQuantity)
            throw new IllegalArgumentException("Invalid quantity : " + quantity);

        remainingOrderQuantity -= quantity;
        status = remainingOrderQuantity == 0  ? OrderStatus.FILLED : OrderStatus.PARTIAL;
    }

    public void cancel(){
        if(status == OrderStatus.CANCELLED || status == OrderStatus.FILLED)
            throw new IllegalArgumentException("The order is already " + status);

        status = OrderStatus.CANCELLED;
    }
    
}
