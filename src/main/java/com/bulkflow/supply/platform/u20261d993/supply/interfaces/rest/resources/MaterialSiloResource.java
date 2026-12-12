package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources;

public record MaterialSiloResource(Long id, String siloCode, String locationCode, CapacityResource availableCapacity, Long activeBookingId, String siloStatus) {
}
