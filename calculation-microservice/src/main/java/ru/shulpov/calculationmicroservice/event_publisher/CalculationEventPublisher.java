package ru.shulpov.calculationmicroservice.event_publisher;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;
import ru.shulpov.calculationmicroservice.constants.KafkaHeaders;
import ru.shulpov.calculationmicroservice.constants.KafkaTopics;
import ru.shulpov.calculationmicroservice.event.CalculationFinishedEvent;

import java.util.UUID;

@Component
@Slf4j
public class CalculationEventPublisher {
    private final KafkaTemplate<String, Message<CalculationFinishedEvent>> kafkaTemplate;

    public CalculationEventPublisher(KafkaTemplate<String, Message<CalculationFinishedEvent>> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishCalculationFinished(CalculationFinishedEvent event) {
        String eventId = UUID.randomUUID().toString();

        Message<CalculationFinishedEvent> message = MessageBuilder
                .withPayload(event)
                .setHeader(KafkaHeaders.MESSAGE_ID, eventId)
                .build();

        kafkaTemplate.send(KafkaTopics.CALCULATION_FINISHED, message);
        log.info("Calculation finished event sent: [event_id = '{}', event = '{}']", eventId, event);
    }
}
