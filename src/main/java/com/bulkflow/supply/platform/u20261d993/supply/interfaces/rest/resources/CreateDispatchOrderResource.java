package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources;

import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloId;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateDispatchOrderResource(
        @NotNull SiloId siloId,
        @NotNull @Valid CapacityResource requestedQuantity,
        @NotNull String requestedAt) {
}
