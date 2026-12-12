package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CapacityResource(@NotNull BigDecimal amount, @NotBlank String unit) {
}
