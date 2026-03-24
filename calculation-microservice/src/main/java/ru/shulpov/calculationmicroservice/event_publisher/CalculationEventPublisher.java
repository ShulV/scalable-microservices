package ru.shulpov.calculationmicroservice.event_publisher;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.shulpov.calculationmicroservice.constants.KafkaHeaders;
import ru.shulpov.calculationmicroservice.constants.KafkaTopics;
import ru.shulpov.calculationmicroservice.event.CalculationFinishedEvent;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Component
@Slf4j
public class CalculationEventPublisher {
    private final KafkaTemplate<String, CalculationFinishedEvent> kafkaTemplate;

    public CalculationEventPublisher(KafkaTemplate<String, CalculationFinishedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishCalculationFinished(CalculationFinishedEvent event) {
        String eventId = UUID.randomUUID().toString();

        ProducerRecord<String, CalculationFinishedEvent> producerRecord =
                new ProducerRecord<>(KafkaTopics.CALCULATION_FINISHED, event);
        producerRecord.headers()
                .add(new RecordHeader(KafkaHeaders.MESSAGE_ID, eventId.getBytes(StandardCharsets.UTF_8)));

        kafkaTemplate.send(producerRecord);

        log.info("Calculation finished event sent: [event_id = '{}', event = '{}']", eventId, event);
    }
}
