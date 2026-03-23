package ru.shulpov.calculationmicroservice.service;

import org.springframework.stereotype.Service;
import ru.shulpov.calculationmicroservice.repository.ExperienceRateRepository;

@Service
public class ExperienceRateService {
    private final ExperienceRateRepository experienceRateRepository;

    public ExperienceRateService(ExperienceRateRepository experienceRateRepository) {
        this.experienceRateRepository = experienceRateRepository;
    }

    public Long getActualAverageSalaryByExperienceYears(Short experienceYears) {
        return experienceRateRepository.findAverageSalaryByExperienceYears(experienceYears);
    }
}
