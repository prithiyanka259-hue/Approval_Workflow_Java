package com.approvalworkflow;

import com.approvalworkflow.command.*;
import com.approvalworkflow.domain.model.Order;
import com.approvalworkflow.domain.model.OrderStatus;
import com.approvalworkflow.port.OrderRepository;
import com.approvalworkflow.port.OrderNotificationPort;
import com.approvalworkflow.service.OrderApplicationService;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrderApplicationServiceTest {

    private static class FakeOrderRepository implements OrderRepository {
        private final Map<UUID, Order> orders = new HashMap<>();

        @Override
        public void save(Order order) {
            orders.put(order.id(), order);
        }

        @Override
        public Optional<Order> findById(UUID orderId) {
            return Optional.ofNullable(orders.get(orderId));
        }
    }

    private static class FakeNotifications implements OrderNotificationPort {
        @Override
        public void orderConfirmed(UUID orderId) {}

        @Override
        public void paymentRecorded(UUID orderId, BigDecimal amount) {}

        @Override
        public void orderCancelled(UUID orderId) {}
    }

    @Test
    void shouldCreateAndConfirmOrder() {
        FakeOrderRepository repository = new FakeOrderRepository();

        OrderApplicationService service = new OrderApplicationService(
            repository, new FakeNotifications()
        );

        UUID orderId = UUID.randomUUID();

        service.createOrder(new CreateOrderCommand(orderId));
        service.addOrderLine(new AddOrderLineCommand(
            orderId, new BigDecimal("100.00"), 2
        ));
        service.confirmOrder(new ConfirmOrderCommand(orderId));

        assertEquals(
            OrderStatus.CONFIRMED,
            repository.findById(orderId).orElseThrow().status()
        );
    }

    @Test
    void shouldRecordPaymentSuccessfully() {
        FakeOrderRepository repository = new FakeOrderRepository();

        OrderApplicationService service = new OrderApplicationService(
            repository, new FakeNotifications()
        );

        UUID orderId = UUID.randomUUID();

        service.createOrder(new CreateOrderCommand(orderId));
        service.addOrderLine(new AddOrderLineCommand(
            orderId, new BigDecimal("100.00"), 2
        ));
        service.confirmOrder(new ConfirmOrderCommand(orderId));
        service.recordPayment(new RecordPaymentCommand(
            orderId, new BigDecimal("200.00")
        ));

        assertEquals(
            OrderStatus.PAID,
            repository.findById(orderId).orElseThrow().status()
        );
    }
}