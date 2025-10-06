package br.com.alura.comex.rabbit;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class EventService {

    private final RabbitTemplate rabbitTemplate;

    public EventService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishUserAction(AuthUserEvent event) {
        publish(RabbitConfig.RK_USERS_CREATED, event, Map.of(
                "eventType", "UserAction",
                "schemaVersion", "1",
                "producer", "usuario-api"
        ));
    }

    public void publish(String routingKey, Object payload, Map<String, String> headers) {
        String correlationId = UUID.randomUUID().toString();

        CorrelationData correlationData = new CorrelationData(correlationId);

        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE_USERS,
                routingKey,
                payload,
                message -> {
                    var props = message.getMessageProperties();
                    props.setContentType("application/json");
                    props.setDeliveryMode(org.springframework.amqp.core.MessageDeliveryMode.PERSISTENT);
                    props.setHeader("x-correlation-id", correlationId);
                    if (headers != null) {
                        headers.forEach((k, v) -> props.setHeader(k, v));
                    }
                    return message;
                },
                correlationData
        );
    }
}
