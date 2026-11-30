package com.project.exchange.engine;

import java.util.LinkedHashMap;

import lombok.Getter;

public class PriceLevel {
    private final LinkedHashMap<Long, Order> orders = new LinkedHashMap<>();

    @Getter
    private long totalQuantity;

    public void add(Order order) {
        orders.put(order.getOrderId(), order);
        totalQuantity += order.getRemainingOrderQuantity();
    }

    public void remove(Order order) {
        Order removed = orders.remove(order.getOrderId());
        if (removed != null)
            totalQuantity -= removed.getRemainingOrderQuantity();
    }

    public Order peekFirst() {
        return orders.isEmpty() ? null : orders.firstEntry().getValue();
    }

    public boolean isEmpty() {
        return orders.isEmpty();
    }

    public void fill(Order order, long quantity){
        order.fill(quantity);

        totalQuantity -= quantity;

        if(order.getRemainingOrderQuantity() == 0)
            orders.remove(order.getOrderId());

    }
}
