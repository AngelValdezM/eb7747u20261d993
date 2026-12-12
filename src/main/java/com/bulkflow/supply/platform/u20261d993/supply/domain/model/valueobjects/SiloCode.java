package com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects;

public record SiloCode(String value) {
    private static final String SILO_CODE_PATTERN = "^BF-[0-9]{6}$";

    public SiloCode {
        if (value == null || !value.matches(SILO_CODE_PATTERN)) {
            throw new IllegalArgumentException("siloCode must match BF-###### (six digits)");
        }
    }
}
