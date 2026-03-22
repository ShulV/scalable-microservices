package ru.shulpov.candidatemicroservice.event_publisher;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.shulpov.candidatemicroservice.constants.KafkaTopics;
import ru.shulpov.candidatemicroservice.event.CandidateCreatedEvent;

@Component
public class CandidateEventPublisher {
    private final KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate;

    public CandidateEventPublisher(KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishCandidateCreated(CandidateCreatedEvent event) {
        kafkaTemplate.send(KafkaTopics.CANDIDATE_CREATED, event);
    }
}

