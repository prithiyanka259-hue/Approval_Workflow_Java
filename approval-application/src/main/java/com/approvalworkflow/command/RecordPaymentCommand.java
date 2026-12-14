package com.approvalworkflow.command;

import java.util.UUID;
import java.math.BigDecimal;

public record RecordPaymentCommand(
    UUID orderId,
    BigDecimal amount
) {}