package com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.StorageUnit;
import com.bulkflow.supply.platform.u20261d993.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.DispatchStatus;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.ProductLineCode;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "dispatch_orders")
@Getter
@Setter
@NoArgsConstructor
public class DispatchOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "silo_id", nullable = false)
    private Long siloId;

    @Column(name = "product_line_code", nullable = false, length = 6)
    private ProductLineCode productLineCode;

    @Column(name = "requested_quantity", nullable = false)
    private BigDecimal requestedQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "requested_unit", nullable = false, length = 3)
    private StorageUnit requestedUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "dispatch_status", nullable = false, length = 10)
    private DispatchStatus dispatchStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;

}
