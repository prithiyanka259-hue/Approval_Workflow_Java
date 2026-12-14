package com.approvalworkflow.domain.model;

import com.approvalworkflow.events.OrderConfirmed;
import com.approvalworkflow.events.PaymentRecorded;
import com.approvalworkflow.events.OrderCancelled;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Order {

    private final UUID id;
    private final List<OrderLine> lines = new ArrayList<>();
    private final List<Object> domainEvents = new ArrayList<>();
    private OrderStatus status;

    public Order(UUID id) {
        this.id = Objects.requireNonNull(id, "Order ID cannot be null");
        this.status = OrderStatus.DRAFT;
    }

    public void addLine(OrderLine line) {
        if (status != OrderStatus.DRAFT) {
            throw new IllegalStateException(
                "Lines can only be added to a draft order"
            );
        }
        lines.add(Objects.requireNonNull(line));
    }

    public void confirm() {
        if (status != OrderStatus.DRAFT) {
            throw new IllegalStateException(
                "Only draft orders can be confirmed"
            );
        }

        if (lines.isEmpty()) {
            throw new IllegalStateException(
                "An order must contain at least one line before confirmation"
            );
        }

        status = OrderStatus.CONFIRMED;
        domainEvents.add(new OrderConfirmed(id));
    }

    public void recordPayment(BigDecimal amount) {
        if (status != OrderStatus.CONFIRMED) {
            throw new IllegalStateException(
                "Only confirmed orders can be paid"
            );
        }

        Objects.requireNonNull(amount, "Payment amount cannot be null");

        status = OrderStatus.PAID;
        domainEvents.add(new PaymentRecorded(id, amount));
    }

    public void cancel() {
        status = OrderStatus.CANCELLED;
        domainEvents.add(new OrderCancelled(id));
    }

    public BigDecimal total() {
        return lines.stream()
            .map(OrderLine::lineTotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public UUID id() {
        return id;
    }

    public OrderStatus status() {
        return status;
    }

    public List<OrderLine> lines() {
        return List.copyOf(lines);
    }

    public List<Object> domainEvents() {
        return List.copyOf(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }
}