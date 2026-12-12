package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloId;

public record DispatchOrderResource(Long id, SiloId siloId, CapacityResource requestedQuantity, String requestedAt) {
}

