package com.lab6.inventoryservice.consumer;

import com.lab6.inventoryservice.model.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryConsumer {
    private static final Logger log = LoggerFactory.getLogger(InventoryConsumer.class);

    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void consume(OrderCreatedEvent event) {
        log.info("Inventory updated for orderId={}, item={}, qty={}",
                event.getOrderId(), event.getItem(), event.getQuantity());
    }
}
