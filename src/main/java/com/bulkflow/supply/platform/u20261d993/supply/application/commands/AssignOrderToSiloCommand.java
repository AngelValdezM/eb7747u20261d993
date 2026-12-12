package com.bulkflow.supply.platform.u20261d993.supply.application.commands;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.MaterialQuantity;

public record AssignOrderToSiloCommand(Long siloId, Long orderId, MaterialQuantity requestedQuantity) {
}
