package com.bulkflow.supply.platform.u20261d993.shared.domain.model.valueobjects;

import java.math.BigDecimal;

public record MaterialQuantity(BigDecimal amount, StorageUnit unit) {
    public MaterialQuantity {
        if (amount == null) {
            throw new IllegalArgumentException("amount is required");
        }
        if (unit == null) {
            throw new IllegalArgumentException("unit is required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("amount must have at most 2 decimals");
        }
        amount = amount.setScale(2);
        if (amount.precision() > 15) {
            throw new IllegalArgumentException("amount exceeds DECIMAL(15,2)");
        }
    }

    public boolean isZero() {
        return amount.signum() == 0;
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnit(MaterialQuantity other) {
        return unit == other.unit;
    }

    public boolean covers(MaterialQuantity other) {
        return amount.compareTo(other.amount) >= 0;
    }

    public MaterialQuantity subtract(MaterialQuantity other) {
        if (!hasSameUnit(other)) {
            throw new IllegalArgumentException("units must match");
        }
        if (!covers(other)) {
            throw new IllegalArgumentException("result must not be negative");
        }
        return new MaterialQuantity(amount.subtract(other.amount), unit);
    }
}
