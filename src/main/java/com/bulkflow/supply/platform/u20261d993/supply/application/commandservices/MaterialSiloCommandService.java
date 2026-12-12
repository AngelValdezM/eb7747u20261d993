package com.bulkflow.supply.platform.u20261d993.supply.application.commandservices;

import com.bulkflow.supply.platform.u20261d993.shared.application.result.Result;

public interface MaterialSiloCommandService {
    Result<MaterialSilo, ApplicationError> handle(AssignOrderToSiloCommand command);
}
