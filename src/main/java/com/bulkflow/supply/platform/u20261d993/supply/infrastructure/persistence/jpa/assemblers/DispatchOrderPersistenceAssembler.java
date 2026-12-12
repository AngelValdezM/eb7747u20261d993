package com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;

public class DispatchOrderPersistenceAssembler {

    private DispatchOrderPersistenceAssembler() {
    }

    public static DispatchOrder toDomainFromPersistence(com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity entity) {
        return DispatchOrder.reconstitute(
                entity.getId(),
                entity.getSiloId(),
                entity.getProductLineCode(),
                entity.getRequestedQuantity(),
                entity.getRequestedUnit(),
                entity.getDispatchStatus(),
                entity.getRequestedAt());
    }

    public static DispatchOrderPersistenceEntity toPersistenceFromDomain(DispatchOrder dispatchOrder) {
        var entity = new DispatchOrderPersistenceEntity();
        entity.setId(dispatchOrder.getId());
        entity.setSiloId(dispatchOrder.getSiloId());
        entity.setProductLineCode(dispatchOrder.getProductLineCode());
        entity.setRequestedQuantity(dispatchOrder.getRequestedQuantity());
        entity.setRequestedUnit(dispatchOrder.getRequestedUnit());
        entity.setDispatchStatus(dispatchOrder.getDispatchStatus());
        entity.setRequestedAt(dispatchOrder.getRequestedAt());
        return entity;
    }
}
