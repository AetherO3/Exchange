package com.project.exchange.engine;

import java.util.LinkedHashMap;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class PriceLevel {
    private LinkedHashMap<Long, Order> orders =  new LinkedHashMap<>();
    private long totalQuantitiy;

    public void add(Order order){
        orders.put(order.getOrderId(), order);
        totalQuantitiy += order.getOrderQuantity();
    }
}
