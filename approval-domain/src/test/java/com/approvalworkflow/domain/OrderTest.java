package com.approvalworkflow.domain;

import com.approvalworkflow.domain.model.Order;
import com.approvalworkflow.domain.model.OrderLine;
import com.approvalworkflow.domain.model.OrderStatus;
import com.approvalworkflow.events.OrderConfirmed;
import com.approvalworkflow.events.PaymentRecorded;
import com.approvalworkflow.events.OrderCancelled;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrderShouldStartInDraft() {
        Order order = new Order(UUID.randomUUID());
        assertEquals(OrderStatus.DRAFT, order.status());
    }

    @Test
    void shouldNotConfirmOrderWithoutLines() {
        Order order = new Order(UUID.randomUUID());
        assertThrows(IllegalStateException.class, order::confirm);
    }

    @Test
    void shouldConfirmOrderWithAtLeastOneLine() {
        Order order = new Order(UUID.randomUUID());
        order.addLine(new OrderLine(new BigDecimal("100.00"), 2));
        order.confirm();
        assertEquals(OrderStatus.CONFIRMED, order.status());
    }

    @Test
    void shouldNotAllowZeroQuantity() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new OrderLine(new BigDecimal("100.00"), 0)
        );
    }

    @Test
    void shouldCalculateOrderTotalCorrectly() {
        Order order = new Order(UUID.randomUUID());
        order.addLine(new OrderLine(new BigDecimal("100.00"), 2));
        assertEquals(new BigDecimal("200.00"), order.total());
    }

    @Test
    void shouldGenerateOrderConfirmedEvent() {
        Order order = new Order(UUID.randomUUID());
        order.addLine(new OrderLine(new BigDecimal("100.00"), 2));

        order.confirm();

        assertTrue(order.domainEvents().get(0) instanceof OrderConfirmed);
    }

    @Test
    void shouldGeneratePaymentRecordedEvent() {
        Order order = new Order(UUID.randomUUID());
        order.addLine(new OrderLine(new BigDecimal("100.00"), 2));
        order.confirm();

        order.recordPayment(new BigDecimal("200.00"));

        assertEquals(OrderStatus.PAID, order.status());
        assertTrue(order.domainEvents().stream()
            .anyMatch(event -> event instanceof PaymentRecorded));
    }

    @Test
    void shouldGenerateOrderCancelledEvent() {
        Order order = new Order(UUID.randomUUID());

        order.cancel();

        assertEquals(OrderStatus.CANCELLED, order.status());
        assertTrue(order.domainEvents().stream()
            .anyMatch(event -> event instanceof OrderCancelled));
    }

    @Test
    void shouldClearDomainEvents() {
        Order order = new Order(UUID.randomUUID());
        order.addLine(new OrderLine(new BigDecimal("100.00"), 1));
        order.confirm();

        order.clearDomainEvents();

        assertTrue(order.domainEvents().isEmpty());
    }
}