package com.approvalworkflow.command;

import java.util.UUID;

public record CreateOrderCommand(UUID orderId) {}