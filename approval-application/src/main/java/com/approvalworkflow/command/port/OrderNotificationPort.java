package com.approvalworkflow.port;

import java.math.BigDecimal;
import java.util.UUID;

public interface OrderNotificationPort {

    void orderConfirmed(UUID orderId);

    void paymentRecorded(UUID orderId, BigDecimal amount);

    void orderCancelled(UUID orderId);
}