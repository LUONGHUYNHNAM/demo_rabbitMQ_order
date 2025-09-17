package com.simulator.orderservice.consume;

import com.simulator.orderservice.entity.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Log
public class PaymentWorker {

    @RabbitListener(queues = "payment.queue")
    public void consume(Order order) {
        log.info("Received order: " + order.getId());
    }
}
