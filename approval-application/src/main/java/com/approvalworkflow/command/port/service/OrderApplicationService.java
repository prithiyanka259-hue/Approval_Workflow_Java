package com.approvalworkflow.service;

import com.approvalworkflow.command.*;
import com.approvalworkflow.domain.model.Order;
import com.approvalworkflow.domain.model.OrderLine;
import com.approvalworkflow.port.OrderRepository;
import com.approvalworkflow.port.OrderNotificationPort;

import java.util.UUID;

public class OrderApplicationService {

    private final OrderRepository repository;
    private final OrderNotificationPort notifications;

    public OrderApplicationService(
        OrderRepository repository,
        OrderNotificationPort notifications
    ) {
        this.repository = repository;
        this.notifications = notifications;
    }

    public void createOrder(CreateOrderCommand command) {
        Order order = new Order(command.orderId());
        repository.save(order);
    }

    public void addOrderLine(AddOrderLineCommand command) {
        Order order = getOrder(command.orderId());

        order.addLine(new OrderLine(
            command.unitPrice(),
            command.quantity()
        ));

        repository.save(order);
    }

    public void confirmOrder(ConfirmOrderCommand command) {
        Order order = getOrder(command.orderId());
        order.confirm();

        repository.save(order);
        notifications.orderConfirmed(order.id());
    }

    public void recordPayment(RecordPaymentCommand command) {
        Order order = getOrder(command.orderId());
        order.recordPayment(command.amount());

        repository.save(order);
        notifications.paymentRecorded(
            order.id(),
            command.amount()
        );
    }

    public void cancelOrder(CancelOrderCommand command) {
        Order order = getOrder(command.orderId());
        order.cancel();

        repository.save(order);
        notifications.orderCancelled(order.id());
    }

    private Order getOrder(UUID orderId) {
        return repository.findById(orderId)
            .orElseThrow(() ->
                new IllegalArgumentException("Order not found")
            );
    }
}