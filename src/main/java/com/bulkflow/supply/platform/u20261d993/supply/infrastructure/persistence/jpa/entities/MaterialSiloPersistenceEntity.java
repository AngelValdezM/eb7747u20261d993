package com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.StorageUnit;
import com.bulkflow.supply.platform.u20261d993.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "material_silos")
@Getter
@Setter
@NoArgsConstructor
public class MaterialSiloPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(name = "silo_code", nullable = false, unique = true, length = 9)
    private String siloCode;

    @Column(name = "location_code", nullable = false, length = 20)
    private String locationCode;

    @Column(name = "available_quantity", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "available_unit", nullable = false, length = 3)
    private StorageUnit availableUnit;

    @Column(name = "active_order_id")
    private Long activeOrderId;

    @Version
    private Long version;



}
