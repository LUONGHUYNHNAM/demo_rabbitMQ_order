package com.simulator.orderservice.controller;

import com.simulator.orderservice.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final RabbitTemplate rabbitTemplate;

    @PostMapping
    public String order(@RequestBody Order order) {
        rabbitTemplate.convertAndSend("order.direct","order.payment", order);
        rabbitTemplate.convertAndSend("order.direct","order.email", order);
        rabbitTemplate.convertAndSend("order.fanout","",order);

        return "Order has been created";
    }

}
