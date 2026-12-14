package com.approvalworkflow.events;

import java.util.UUID;

public record OrderCancelled(UUID orderId) {
}