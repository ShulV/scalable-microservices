package ru.shulpov.calculationmicroservice.service;

import org.springframework.stereotype.Service;
import ru.shulpov.calculationmicroservice.model.Idempotency;
import ru.shulpov.calculationmicroservice.repository.IdempotencyRepository;

@Service
public class IdempotencyService {
    private final IdempotencyRepository idempotencyRepository;

    public IdempotencyService(IdempotencyRepository idempotencyRepository) {
        this.idempotencyRepository = idempotencyRepository;
    }

    public void save(Idempotency idempotency) {
        idempotencyRepository.save(idempotency);
    }

    public boolean existsById(String id) {
        return idempotencyRepository.existsById(id);
    }
}
