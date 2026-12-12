package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20261d993.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources.CreateDispatchOrderResource;

public class CreateDispatchOrderCommandFromResourceAssembler {

    private CreateDispatchOrderCommandFromResourceAssembler() {
    }

    public static CreateDispatchOrderCommand toCommandFromResource(CreateDispatchOrderResource resource) {
        return new CreateDispatchOrderCommand(
                resource.siloId(),
                resource.requestedQuantity().amount(),
                resource.requestedQuantity().unit(),
                resource.requestedAt());
    }
}
