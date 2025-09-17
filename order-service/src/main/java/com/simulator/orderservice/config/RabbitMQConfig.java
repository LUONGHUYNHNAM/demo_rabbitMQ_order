package com.simulator.orderservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange("order.direct");
    }

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange("order.fanout");
    }

    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange("order.topic");
    }

    @Bean
    public Queue paymentQueue() {
        return QueueBuilder.durable("payment.queue").build();
    }

    @Bean
    public Queue emailQueue() {
        return QueueBuilder.durable("email.queue").build();
    }

    @Bean
    public Queue logQueue() {
        return QueueBuilder.durable("log.queue").build();
    }

    @Bean
    public Queue dltQueue () {
        return QueueBuilder.durable("dlt.queue").build();
    }

    @Bean
    public Binding paymentBinding(DirectExchange directExchange, Queue paymentQueue) {
        return BindingBuilder.bind(paymentQueue).to(directExchange).with("order.payment");
    }

    @Bean
    public Binding emailBinding(DirectExchange directExchange, Queue emailQueue) {
        return BindingBuilder.bind(emailQueue).to(directExchange).with("order.email");
    }

    @Bean
    public Binding logBinding(FanoutExchange directExchange, Queue logQueue) {
        return BindingBuilder.bind(logQueue).to(directExchange);
    }

//    Config convert to object json

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter);
        return template;
    }


}
