package com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects;

import java.util.regex.Pattern;

public record SiloId(String value) {

    public SiloId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("siloId cannot be null or blank");
        }
    }
}
