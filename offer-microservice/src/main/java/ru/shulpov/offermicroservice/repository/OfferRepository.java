package ru.shulpov.offermicroservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.shulpov.offermicroservice.model.Offer;

@Repository
public interface OfferRepository extends MongoRepository<Offer, Long> {
}
