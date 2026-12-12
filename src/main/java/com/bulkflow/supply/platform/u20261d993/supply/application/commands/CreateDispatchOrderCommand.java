package com.bulkflow.supply.platform.u20261d993.supply.application.commands;

import java.math.BigDecimal;

public record CreateDispatchOrderCommand(Long orderId, Long siloId, BigDecimal amount, String unit, String requestedAt) {
}
