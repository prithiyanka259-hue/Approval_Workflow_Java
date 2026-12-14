package com.approvalworkflow.adapter;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryOrderNotificationAdapterTest {

    @Test
    void shouldRecordOrderConfirmedNotification() {
        InMemoryOrderNotificationAdapter adapter =
            new InMemoryOrderNotificationAdapter();

        UUID orderId = UUID.randomUUID();

        adapter.orderConfirmed(orderId);

        assertEquals(
            1,
            adapter.getNotifications().size()
        );
        assertTrue(
            adapter.getNotifications().get(0).contains("Order confirmed")
        );
    }

    @Test
    void shouldRecordPaymentNotification() {
        InMemoryOrderNotificationAdapter adapter =
            new InMemoryOrderNotificationAdapter();

        UUID orderId = UUID.randomUUID();

        adapter.paymentRecorded(orderId, new BigDecimal("200.00"));

        assertEquals(
            1,
            adapter.getNotifications().size()
        );
        assertTrue(
            adapter.getNotifications().get(0).contains("Payment recorded")
        );
    }
}