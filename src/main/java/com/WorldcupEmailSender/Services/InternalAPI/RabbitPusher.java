package com.WorldcupEmailSender.Services.InternalAPI;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitPusher {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public RabbitPusher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void push(String message, String routingKey) {
        rabbitTemplate.convertAndSend("direct-exchange", routingKey, message);
    }
}


