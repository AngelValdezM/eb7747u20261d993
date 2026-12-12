package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources.CapacityResource;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources.MaterialSiloResource;

public class MaterialSiloResourceFromEntityAssembler {
    private MaterialSiloResourceFromEntityAssembler() {
    }

    public static MaterialSiloResource toResourceFromEntity(MaterialSilo materialSilo) {
        return new MaterialSiloResource(
                materialSilo.getId(),
                materialSilo.getSiloCode().value(),
                materialSilo.getLocationCode(),
                new CapacityResource(materialSilo.getAvailableQuantity().amount(), materialSilo.getAvailableQuantity().unit().name()),
                materialSilo.getActiveOrderId(),
                materialSilo.getSiloStatus().name()
        );
    }
}
