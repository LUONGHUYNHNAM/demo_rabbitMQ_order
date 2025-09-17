package com.simulator.orderservice.consume;

import com.simulator.orderservice.entity.Order;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class LogWorker {

    @RabbitListener(queues = "log.queue")
    public void consume(Order order) {
        log.info("Logged order: " + order.getId());
    }
}
