package com.approvalworkflow.command;

import java.util.UUID;

public record ConfirmOrderCommand(UUID orderId) {}