package com.approvalworkflow.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public record OrderLine(BigDecimal unitPrice, int quantity) {

    public OrderLine {
        Objects.requireNonNull(unitPrice, "Unit price cannot be null");

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be a positive whole number"
            );
        }
    }

    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}