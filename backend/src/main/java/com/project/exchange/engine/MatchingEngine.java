package com.project.exchange.engine;

import java.util.*;

public class MatchingEngine {

    private final TreeMap<Long, PriceLevel> asks = new TreeMap<>();
    private final TreeMap<Long, PriceLevel> bids = new TreeMap<>(Comparator.reverseOrder());

    public List<Trade> newOrder(Order order) {

        List<Trade> tradesMade = new ArrayList<>();

        TreeMap<Long, PriceLevel> opposite = order.getOrderSide() == Side.BUY ? asks : bids;
        TreeMap<Long, PriceLevel> same = order.getOrderSide() == Side.BUY ? bids : asks;

        while (!opposite.isEmpty()
                && (order.getOrderSide() == Side.BUY ? order.getOrderPrice() >= opposite.firstKey()
                        : order.getOrderPrice() <= opposite.firstKey())
                && order.getRemainingOrderQuantity() != 0) {

            PriceLevel restingOrders = opposite.firstEntry().getValue();

            Order resting = restingOrders.peekFirst();

            long tradePrice = opposite.firstKey(),
                    tradeQuantity = Math.min(order.getRemainingOrderQuantity(), resting.getRemainingOrderQuantity()),
                    buyId = order.getOrderSide() == Side.BUY ? order.getOrderId() : resting.getOrderId(),
                    sellId = order.getOrderSide() == Side.BUY ? resting.getOrderId() : order.getOrderId();

            tradesMade.add(new Trade(buyId, sellId, tradePrice, tradeQuantity, System.currentTimeMillis()));

            order.fill(tradeQuantity);

            restingOrders.fill(resting, tradeQuantity);

            if (restingOrders.isEmpty())
                opposite.remove(tradePrice);

        }

        if (order.getRemainingOrderQuantity() != 0)
            same.computeIfAbsent(order.getOrderPrice(), k -> new PriceLevel()).add(order);

        return tradesMade;
    }

}
