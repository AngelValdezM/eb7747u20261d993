package com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.DispatchStatus;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.ProductLineCode;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloCode;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloId;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class DispatchOrder {
    private Long id;
    private SiloId siloId;
    private ProductLineCode productLineCode;
    private MaterialQuantity requestedQuantity;
    private DispatchStatus dispatchStatus;
    private LocalDateTime requestedAt;
}
