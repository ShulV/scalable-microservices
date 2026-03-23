package ru.shulpov.calculationmicroservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.shulpov.calculationmicroservice.model.Idempotency;

@Repository
public interface IdempotencyRepository extends JpaRepository<Idempotency, String> {
}
