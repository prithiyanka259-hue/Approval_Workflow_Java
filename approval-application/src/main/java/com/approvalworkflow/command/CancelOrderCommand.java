package com.approvalworkflow.command;

import java.util.UUID;

public record CancelOrderCommand(UUID orderId) {}