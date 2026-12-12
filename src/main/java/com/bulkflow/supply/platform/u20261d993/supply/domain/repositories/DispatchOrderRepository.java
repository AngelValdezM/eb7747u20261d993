package com.bulkflow.supply.platform.u20261d993.supply.domain.repositories;

import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.DispatchOrder;

public interface DispatchOrderRepository {
    DispatchOrder save(DispatchOrder order);
}
