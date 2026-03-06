package com.lab6.billingservice.consumer;

import com.lab6.billingservice.model.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BillingConsumer {
    private static final Logger log = LoggerFactory.getLogger(BillingConsumer.class);

    @KafkaListener(topics = "order-topic", groupId = "billing-group")
    public void consume(OrderCreatedEvent event) {
        log.info("Invoice generated for orderId={}, item={}, qty={}",
                event.getOrderId(), event.getItem(), event.getQuantity());
    }
}
