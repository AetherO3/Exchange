package com.project.exchange.engine;

import java.util.*;

public class MatchingEngine {

    private final TreeMap<Long, PriceLevel> asks = new TreeMap<>();
    private final TreeMap<Long, PriceLevel> bids = new TreeMap<>(Comparator.reverseOrder());
    private final HashMap<Long, Order> orderIndex = new HashMap<>();

    public List<Trade> addOrder(Order order) {

        List<Trade> tradesMade = new ArrayList<>();

        TreeMap<Long, PriceLevel> opposite = order.getOrderSide() == Side.BUY ? asks : bids,
                same = order.getOrderSide() == Side.BUY ? bids : asks;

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

            if (resting.getRemainingOrderQuantity() == 0)
                orderIndex.remove(resting.getOrderId());

            if (restingOrders.isEmpty())
                opposite.remove(tradePrice);
        }

        if (order.getRemainingOrderQuantity() != 0) {
            same.computeIfAbsent(order.getOrderPrice(), k -> new PriceLevel()).add(order);
            orderIndex.put(order.getOrderId(), order);
        }

        return tradesMade;
    }

    public void cancelOrder(Long id, Long userId) {
        Order order = orderIndex.get(id);

        // TODO: Custom Order not found exception 404
        if (order == null)
            throw new IllegalArgumentException("The id : " + id + ", does not exist.");

        // TODO: Custom not your order exception 403
        if (!userId.equals(order.getUserId()))
            throw new IllegalArgumentException("Only the user can delete their order.");

        long orderPrice = order.getOrderPrice();

        TreeMap<Long, PriceLevel> same = order.getOrderSide() == Side.BUY ? bids : asks;

        PriceLevel level = same.get(orderPrice);

        level.remove(order);
        order.cancel();

        if (level.isEmpty())
            same.remove(orderPrice);

        orderIndex.remove(id);
    }

    public List<Trade> update(long orderId, long userId, long newPrice, long newQty, long newOrderId) {
        if (newPrice <= 0 || newQty <= 0)
            throw new IllegalArgumentException("Price and quantity must be positive.");

        Order order = orderIndex.get(orderId);

        cancelOrder(orderId, userId);

        Order newOrder = new Order(newOrderId, userId, order.getOrderSide(), newPrice,
                newQty, System.currentTimeMillis());

        return addOrder(newOrder);
    }

}
