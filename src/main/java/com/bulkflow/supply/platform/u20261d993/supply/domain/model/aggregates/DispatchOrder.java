package com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.DispatchStatus;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.ProductLineCode;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloId;
import lombok.Getter;

import java.time.LocalDateTime;

import static java.lang.Character.FORMAT;

@Getter
public class DispatchOrder {
    private Long id;
    private SiloId siloId;
    private ProductLineCode productLineCode;
    private MaterialQuantity requestedQuantity;
    private DispatchStatus dispatchStatus;
    private LocalDateTime requestedAt;

    public DispatchOrder(SiloId siloId, ProductLineCode productLineCode, MaterialQuantity requestedQuantity,
                         LocalDateTime requestedAt) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id must be positive");
        }
        if (siloId == null) {
            throw new IllegalArgumentException("siloId is required");
        }
        if (productLineCode == null) {
            throw new IllegalArgumentException("productLineCode is required");
        }
        if (requestedQuantity == null || !requestedQuantity.isPositive()) {
            throw new IllegalArgumentException("requested amount must be greater than zero");
        }
        if (dispatchStatus == null) {
            throw new IllegalArgumentException("dispatchStatus is required");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("requestedAt must not be in the future");
        }
        this.id = id;
        this.siloId = siloId;
        this.productLineCode = productLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = dispatchStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    private DispatchOrder(SiloId siloId, ProductLineCode productLineCode, MaterialQuantity requestedQuantity,
                           DispatchStatus dispatchStatus, LocalDateTime requestedAt) {
        this.id = id;
        this.siloId = siloId;
        this.productLineCode = productLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = dispatchStatus;
        this.requestedAt = requestedAt;
    }

    public DispatchOrder(Long id, SiloId siloId, ProductLineCode productLineCode, MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus, LocalDateTime requestedAt) {
    }

    public static DispatchOrder reconstitute(Long id, SiloId siloId, ProductLineCode productLineCode,
                                              MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus,
                                              LocalDateTime requestedAt) {
        return new DispatchOrder(id, siloId, productLineCode, requestedQuantity, dispatchStatus, requestedAt);
    }

    public static LocalDateTime parseRequestedAt(String text) {
        return LocalDateTime.parse(text);
    }
}