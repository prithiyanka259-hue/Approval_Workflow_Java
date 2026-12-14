package com.approvalworkflow;

import com.approvalworkflow.adapter.InMemoryOrderNotificationAdapter;
import com.approvalworkflow.adapter.InMemoryOrderRepository;
import com.approvalworkflow.adapter.SystemTimeProvider;
import com.approvalworkflow.service.OrderApplicationService;

import java.math.BigDecimal;
import java.util.UUID;

public class Application {

    public static void main(String[] args) {

        InMemoryOrderRepository repository =
            new InMemoryOrderRepository();

        InMemoryOrderNotificationAdapter notifications =
            new InMemoryOrderNotificationAdapter();

        SystemTimeProvider timeProvider =
            new SystemTimeProvider();

        OrderApplicationService orderService =
            new OrderApplicationService(repository, notifications);

        UUID orderId = UUID.randomUUID();

        orderService.createOrder(
            new com.approvalworkflow.command.CreateOrderCommand(orderId)
        );

        orderService.addOrderLine(
            new com.approvalworkflow.command.AddOrderLineCommand(
                orderId,
                new BigDecimal("100.00"),
                2
            )
        );

        orderService.confirmOrder(
            new com.approvalworkflow.command.ConfirmOrderCommand(orderId)
        );

        orderService.recordPayment(
            new com.approvalworkflow.command.RecordPaymentCommand(
                orderId,
                new BigDecimal("200.00")
            )
        );

        System.out.println("Approval Workflow Started!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Status: " +
            repository.findById(orderId).orElseThrow().status());
        System.out.println("Current Time: " + timeProvider.currentTime());
        System.out.println("Notifications: " +
            notifications.getNotifications());
    }
}