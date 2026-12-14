package com.approvalworkflow.command;

import java.math.BigDecimal;
import java.util.UUID;

public record AddOrderLineCommand(
    UUID orderId,
    BigDecimal unitPrice,
    int quantity
) {}