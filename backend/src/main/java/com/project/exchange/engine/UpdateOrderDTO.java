package com.project.exchange.engine;

import jakarta.validation.constraints.Positive;

public record UpdateOrderDTO(@Positive long orderPrice, @Positive long orderQuantity) {
}
