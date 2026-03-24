package ru.shulpov.offermicroservice.controller;

import org.springframework.web.bind.annotation.RestController;
import ru.shulpov.offermicroservice.service.OfferService;

@RestController
public class OfferController {
    private final OfferService offerService;

    public OfferController(OfferService offerService) {
        this.offerService = offerService;
    }
}
