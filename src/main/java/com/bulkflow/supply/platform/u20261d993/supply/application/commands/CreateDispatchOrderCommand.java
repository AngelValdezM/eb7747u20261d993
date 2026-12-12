package com.bulkflow.supply.platform.u20261d993.supply.application.commands;

import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloId;

import java.math.BigDecimal;

public record CreateDispatchOrderCommand(SiloId siloId, BigDecimal amount, String unit, String requestedAt) {
}
