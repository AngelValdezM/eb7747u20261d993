package com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u20261d993.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dispatch_orders")
@Getter
@Setter
@NoArgsConstructor
public class DispatchOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {
}
