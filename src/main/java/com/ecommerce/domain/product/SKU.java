package com.ecommerce.domain.product;

import com.ecommerce.domain.exception.InvalidSKUException;

public record SKU (String value){
    private static final String REGEX = "^[A-Z]{3}-\\d{4,6}$";

    public SKU {
        if (value == null || !value.matches(REGEX)) {
            throw new InvalidSKUException("Invalid SKU format");
        }
    }
}
