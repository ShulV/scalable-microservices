package ru.shulpov.calculationmicroservice.service;

import org.springframework.stereotype.Service;
import ru.shulpov.calculationmicroservice.repository.LevelRateRepository;

@Service
public class LevelRateService {
    private final LevelRateRepository levelRateRepository;

    public LevelRateService(LevelRateRepository levelRateRepository) {
        this.levelRateRepository = levelRateRepository;
    }

    public Long findAverageSalaryByName(String name) {
        return levelRateRepository.findAverageSalaryByName(name);
    }
}
