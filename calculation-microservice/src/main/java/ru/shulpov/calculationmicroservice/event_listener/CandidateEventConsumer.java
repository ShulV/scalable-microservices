package ru.shulpov.calculationmicroservice.event_listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shulpov.calculationmicroservice.constants.KafkaGroupId;
import ru.shulpov.calculationmicroservice.constants.KafkaHeaders;
import ru.shulpov.calculationmicroservice.constants.KafkaTopics;
import ru.shulpov.calculationmicroservice.event.CalculationFinishedEvent;
import ru.shulpov.calculationmicroservice.event.CandidateCreatedEvent;
import ru.shulpov.calculationmicroservice.event_publisher.CalculationEventPublisher;
import ru.shulpov.calculationmicroservice.model.Idempotency;
import ru.shulpov.calculationmicroservice.service.CalculationService;
import ru.shulpov.calculationmicroservice.service.IdempotencyService;

import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@Service
public class CandidateEventConsumer {

    private final CalculationService calculationService;
    private final CalculationEventPublisher calculationEventPublisher;
    private final IdempotencyService idempotencyService;

    public CandidateEventConsumer(CalculationService calculationService,
                                  CalculationEventPublisher calculationEventPublisher, IdempotencyService idempotencyService) {
        this.calculationService = calculationService;
        this.calculationEventPublisher = calculationEventPublisher;
        this.idempotencyService = idempotencyService;
    }

    @Transactional
    @KafkaListener(topics = KafkaTopics.CANDIDATE_CREATED, groupId = KafkaGroupId.CALCULATION_SERVICE)
    public void handle(@Payload CandidateCreatedEvent message,
                       @Headers MessageHeaders headers,
                       @Header(value = KafkaHeaders.MESSAGE_ID, required = false) String messageId,
                       Acknowledgment ack) {
        String idempotencyId = messageId + ":" + message.id();
        if (idempotencyService.existsById(idempotencyId)) {
            log.warn("Candidate create event has already been processed: [idempotency_id = '{}', message = '{}']",
                    idempotencyId, message);
            ack.acknowledge();
            return;
        }

        idempotencyService.save(new Idempotency(idempotencyId, LocalDateTime.now()));
        long recommendedSalary = calculationService.calculateRecommendedSalary(
                message.level(), message.experienceInYears(), message.currentSalary());
        CalculationFinishedEvent calculationFinishedEvent = new CalculationFinishedEvent(
                message.id(),
                message.name(),
                message.level(),
                message.experienceInYears(),
                message.currentSalary(),
                recommendedSalary);
//        calculationEventPublisher.publishCalculationFinished(calculationFinishedEvent);
        ack.acknowledge();
        log.info("Calculation finished: [recommended_salary = '{}']", recommendedSalary);

    }

}