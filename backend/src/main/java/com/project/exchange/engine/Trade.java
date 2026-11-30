package com.project.exchange.engine;

public record Trade(long buyOrderId, long sellOrderId, long price, long quantity, long timestamp) { }
