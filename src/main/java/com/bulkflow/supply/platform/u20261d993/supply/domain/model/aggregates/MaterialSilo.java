package com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloCode;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects.SiloStatus;
import lombok.Getter;

@Getter
public class MaterialSilo {
    private Long id;
    private SiloCode siloCode;
    private String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    private Long version;

    public MaterialSilo(SiloCode siloCode, String locationCode, MaterialQuantity availableQuantity) {
        if (siloCode == null) {
            throw new IllegalArgumentException("siloCode is required");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("locationCode is required");
        }
        if (availableQuantity == null) {
            throw new IllegalArgumentException("availableQuantity is required");
        }
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
    }

    private MaterialSilo(Long id, SiloCode siloCode, String locationCode, MaterialQuantity availableQuantity,
                         Long activeOrderId, Long version) {
        this(siloCode, locationCode, availableQuantity);
        this.id = id;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    public static MaterialSilo reconstitute(Long id, SiloCode siloCode, String locationCode,
                                            MaterialQuantity availableQuantity, Long activeOrderId, Long version) {
        return new MaterialSilo(id, siloCode, locationCode, availableQuantity, activeOrderId, version);
    }

    public SiloStatus getSiloStatus() {
        return availableQuantity.isPositive() && activeOrderId == null
                ? SiloStatus.AVAILABLE
                : SiloStatus.UNAVAILABLE;
    }

    public boolean isEligibleForDispatch() {
        return getSiloStatus() == SiloStatus.AVAILABLE;
    }

    public boolean hasSameUnit(MaterialQuantity requested) {
        return availableQuantity.hasSameUnit(requested);
    }

    public boolean hasEnoughQuantity(MaterialQuantity requested) {
        return availableQuantity.covers(requested);
    }

    public void assignOrder(Long orderId, MaterialQuantity requested) {
        if (!isEligibleForDispatch()) {
            throw new IllegalStateException("material silo is not eligible for dispatch");
        }
        this.availableQuantity = availableQuantity.subtract(requested);
        this.activeOrderId = orderId;
    }
}
