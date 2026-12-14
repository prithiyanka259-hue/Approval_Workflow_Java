package com.approvalworkflow.events;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentRecorded(UUID orderId, BigDecimal amount) {
}