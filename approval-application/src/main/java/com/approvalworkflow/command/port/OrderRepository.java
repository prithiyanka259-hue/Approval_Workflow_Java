package com.approvalworkflow.port;

import com.approvalworkflow.domain.model.Order;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository {

    void save(Order order);

    Optional<Order> findById(UUID orderId);
}