package com.approvalworkflow.events;

import java.util.UUID;

public record OrderConfirmed(UUID orderId) {
}