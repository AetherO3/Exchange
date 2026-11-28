package com.project.exchange.engine;

public record Trade(Long buyOrderId, Long sellOrderId, double price, double quantitiy, long timestamp) { }
