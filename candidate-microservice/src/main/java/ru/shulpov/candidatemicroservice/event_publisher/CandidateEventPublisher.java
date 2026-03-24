package ru.shulpov.candidatemicroservice.event_publisher;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.shulpov.candidatemicroservice.constants.KafkaHeaders;
import ru.shulpov.candidatemicroservice.constants.KafkaTopics;
import ru.shulpov.candidatemicroservice.event.CandidateCreatedEvent;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Component
@Slf4j
public class CandidateEventPublisher {
    private final KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate;

    public CandidateEventPublisher(KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishCandidateCreated(CandidateCreatedEvent event) {
        String eventId = UUID.randomUUID().toString();

        ProducerRecord<String, CandidateCreatedEvent> producerRecord =
                new ProducerRecord<>(KafkaTopics.CANDIDATE_CREATED, event);
        producerRecord.headers()
                .add(new RecordHeader(KafkaHeaders.MESSAGE_ID, eventId.getBytes(StandardCharsets.UTF_8)));

        kafkaTemplate.send(producerRecord);
        log.info("Candidate created event sent: [event_id = '{}', event = '{}']", eventId, event);
    }
}

