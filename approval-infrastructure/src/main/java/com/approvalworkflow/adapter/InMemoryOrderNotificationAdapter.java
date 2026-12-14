package com.approvalworkflow.adapter;

import com.approvalworkflow.port.OrderNotificationPort;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InMemoryOrderNotificationAdapter
        implements OrderNotificationPort {

    private final List<String> notifications = new ArrayList<>();

    @Override
    public void orderConfirmed(UUID orderId) {
        notifications.add("Order confirmed: " + orderId);
    }

    @Override
    public void paymentRecorded(UUID orderId, BigDecimal amount) {
        notifications.add(
            "Payment recorded: " + orderId + ", Amount: " + amount
        );
    }

    @Override
    public void orderCancelled(UUID orderId) {
        notifications.add("Order cancelled: " + orderId);
    }

    public List<String> getNotifications() {
        return List.copyOf(notifications);
    }
}