package com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloCode;
import com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.entities.MaterialSiloPersistenceEntity;

public class MaterialSiloPersistenceAssembler {

    private MaterialSiloPersistenceAssembler() {

    }

    public static MaterialSilo toDomainFromPersistence(MaterialSiloPersistenceEntity entity) {
        return MaterialSilo.reconstitute(
                entity.getId(),
                new SiloCode(entity.getSiloCode()),
                entity.getLocationCode(),
                new MaterialQuantity(entity.getAvailableQuantity(), entity.getAvailableUnit()),
                entity.getActiveOrderId(),
                entity.getVersion());
    }

    public static MaterialSiloPersistenceEntity toPersistenceFromDomain(MaterialSilo silo) {
        var entity = new MaterialSiloPersistenceEntity();
        entity.setId(silo.getId());
        entity.setVersion(silo.getVersion());
        entity.setSiloCode(silo.getSiloCode().value());
        entity.setLocationCode(silo.getLocationCode());
        entity.setAvailableQuantity(silo.getAvailableQuantity().amount());
        entity.setAvailableUnit(silo.getAvailableQuantity().unit());
        entity.setActiveOrderId(silo.getActiveOrderId());
        return entity;
    }
}
