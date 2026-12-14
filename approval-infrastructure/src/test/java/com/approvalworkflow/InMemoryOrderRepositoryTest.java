package com.approvalworkflow.adapter;

import com.approvalworkflow.domain.model.Order;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryOrderRepositoryTest {

    @Test
    void shouldSaveAndFindOrder() {
        InMemoryOrderRepository repository =
            new InMemoryOrderRepository();

        UUID orderId = UUID.randomUUID();
        Order order = new Order(orderId);

        repository.save(order);

        Order foundOrder = repository.findById(orderId).orElseThrow();

        assertEquals(orderId, foundOrder.id());
        assertEquals(order, foundOrder);
    }

    @Test
    void shouldReturnEmptyWhenOrderDoesNotExist() {
        InMemoryOrderRepository repository =
            new InMemoryOrderRepository();

        assertTrue(repository.findById(UUID.randomUUID()).isEmpty());
    }
}