package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources.CapacityResource;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources.DispatchOrderResource;

public class DispatchOrderResourceFromEntityAssembler {

    private DispatchOrderResourceFromEntityAssembler() {
    }

    public static DispatchOrderResource toResourceFromEntity(DispatchOrder entity) {
        return new DispatchOrderResource(
                entity.getId(),
                entity.getSiloId(),
                new CapacityResource(entity.getRequestedQuantity().amount(), entity.getRequestedQuantity().unit().name()),
                entity.getDispatchStatus().name());
    }
}
