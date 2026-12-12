package com.bulkflow.supply.platform.u20261d993.supply.application.commandservices;

import com.bulkflow.supply.platform.u20261d993.shared.application.result.Result;
import com.bulkflow.supply.platform.u20261d993.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.DispatchOrder;

public interface DispatchOrderCommandService {
    Result<DispatchOrder, AbstractMethodError> handle(CreateDispatchOrderCommand command);
}
