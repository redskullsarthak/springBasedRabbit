package com.WorldcupEmailSender.Utils;

import com.WorldcupEmailSender.models.DTOs.AlertDto;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class rmqProducer {
    private final RabbitTemplate rabbitTemplate;
    
    public rmqProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    
    public static final String QUEUE_NAME = "rmq";
    public static final String EXCHANGE_NAME="rmq_exchange";
    public static final String ROUTING_KEY="rmq_routing_key";
    
    public void sendAlert(AlertDto alertDto){
        if(alertDto == null) {
            throw new IllegalArgumentException("Alert DTO cannot be null");
        }
        try {
            rabbitTemplate.convertAndSend(QUEUE_NAME,EXCHANGE_NAME,alertDto);
        } catch(Exception e) {
            throw new RuntimeException("Failed to send alert to RabbitMQ: " + e.getMessage(), e);
        }
    }
}
