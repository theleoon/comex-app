package br.com.alura.comex.rabbit;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_USERS = "users-actions-exchange";// topic
    public static final String QUEUE_USERS_CREATED = "users.actions.q";
    public static final String QUEUE_USERS_CREATED_DLQ = "users.actions.dlq";
    public static final String RK_USERS_CREATED = "users.actions"; // routing key

    @Bean
    TopicExchange usersExchange() {
        return ExchangeBuilder.topicExchange(EXCHANGE_USERS)
                .durable(true)
                .build();
    }

    @Bean
    Queue usersCreatedQueue() {
        return QueueBuilder.durable(QUEUE_USERS_CREATED)
                .withArgument("x-dead-letter-exchange", EXCHANGE_USERS)
                .withArgument("x-dead-letter-routing-key", RK_USERS_CREATED + ".dlq")
                .build();
    }

    @Bean
    Queue usersCreatedDlq() {
        return QueueBuilder.durable(QUEUE_USERS_CREATED_DLQ).build();
    }

    @Bean
    Binding usersCreatedBinding() {
        return BindingBuilder.bind(usersCreatedQueue())
                .to(usersExchange())
                .with(RK_USERS_CREATED);
    }

    @Bean
    Binding usersCreatedDlqBinding() {
        return BindingBuilder.bind(usersCreatedDlq())
                .to(usersExchange())
                .with(RK_USERS_CREATED + ".dlq");
    }

    @Bean
    Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    RabbitTemplate rabbitTemplate(CachingConnectionFactory connectionFactory,
                                  Jackson2JsonMessageConverter converter) {
        connectionFactory.setPublisherConfirmType(CachingConnectionFactory.ConfirmType.CORRELATED);
        connectionFactory.setPublisherReturns(true);

        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        template.setMandatory(true);

        // Confirm callback (ack/nack do broker para publicação no exchange)
        template.setConfirmCallback((correlationData, ack, cause) -> {
            String id = correlationData != null ? correlationData.getId() : "null";
            if (!ack) {
                System.err.println("[CONFIRM][NACK] id=" + id + " cause=" + cause);
            } else {
                System.out.println("[CONFIRM][ACK] id=" + id);
            }
        });

        // Return callback (mensagem não roteada para nenhuma fila)
        template.setReturnsCallback(returned -> {
            System.err.println("[RETURN] replyCode=" + returned.getReplyCode()
                    + " replyText=" + returned.getReplyText()
                    + " exchange=" + returned.getExchange()
                    + " routingKey=" + returned.getRoutingKey()
                    + " body=" + new String(returned.getMessage().getBody()));
        });

        return template;
    }

}
