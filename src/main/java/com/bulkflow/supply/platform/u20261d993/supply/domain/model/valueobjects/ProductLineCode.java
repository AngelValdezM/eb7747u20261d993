package com.bulkflow.supply.platform.u20261d993.supply.domain.model.valueobjects;

import java.util.regex.Pattern;

public record ProductLineCode(String value) {

    private static final Pattern FORMAT = Pattern.compile("^[A-Z]{3}[0-9]{3}$");

    public ProductLineCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("productLineCode cannot be null or blank");
        }
        if (!FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException("productLineCode must be in the format XXX000");
        }
    }
}
