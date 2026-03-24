package ru.shulpov.offermicroservice.service;

import org.springframework.stereotype.Service;
import ru.shulpov.offermicroservice.model.Offer;
import ru.shulpov.offermicroservice.repository.OfferRepository;

import java.util.List;

@Service
public class OfferService {
    private final OfferRepository offerRepository;

    public OfferService(OfferRepository offerRepository) {
        this.offerRepository = offerRepository;
    }

    public void save(Offer offer) {
        offerRepository.save(offer);
    }

    public List<Offer> findAll() {
        return offerRepository.findAll();
    }
}
