package ru.shulpov.offermicroservice.event_listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shulpov.offermicroservice.constants.KafkaGroupId;
import ru.shulpov.offermicroservice.constants.KafkaHeaders;
import ru.shulpov.offermicroservice.constants.KafkaTopics;
import ru.shulpov.offermicroservice.event.CalculationFinishedEvent;
import ru.shulpov.offermicroservice.model.Offer;
import ru.shulpov.offermicroservice.service.OfferService;

import java.util.UUID;


@Slf4j
@Service
public class CalculationEventConsumer {

    private final OfferService offerService;

    public CalculationEventConsumer(OfferService offerService) {
        this.offerService = offerService;
    }

    @Transactional
    @KafkaListener(topics = KafkaTopics.CALCULATION_FINISHED, groupId = KafkaGroupId.OFFER_SERVICE)
    public void handle(@Payload CalculationFinishedEvent message,
                       @Headers MessageHeaders headers,
                       @Header(value = KafkaHeaders.MESSAGE_ID, required = false) String messageId,
                       Acknowledgment ack) {
//        String idempotencyId = messageId + ":" + message.candidateId();
//        if (!idempotencyService.tryMarkProcessed(idempotencyId)) {
//            log.warn("Calculation create event has already been processed: [idempotency_id = '{}', message = '{}']",
//                    idempotencyId, message);
//            ack.acknowledge();
//            return;
//        }

        Offer offer = new Offer(
                UUID.randomUUID().toString(),
                message.candidateId(),
                message.name(),
                message.level(),
                message.experienceInYears(),
                message.currentSalary(),
                message.recommendedSalary());
        offerService.save(offer);
        ack.acknowledge();
        log.info("Offer was saved: [offer = '{}']", offer);

    }

}