package ru.shulpov.calculationmicroservice.service;

import org.springframework.stereotype.Service;

@Service
public class CalculationService {
    private final ExperienceRateService experienceRateService;
    private final LevelRateService levelRateService;

    public CalculationService(ExperienceRateService experienceRateService, LevelRateService levelRateService) {
        this.experienceRateService = experienceRateService;
        this.levelRateService = levelRateService;
    }

    public Long calculateRecommendedSalary(String level, Short experienceYears, Long currentSalary) {
        long averageSalaryForLevel = levelRateService.findAverageSalaryByName(level);
        long averageSalaryForExperienceYears = experienceRateService
                .getActualAverageSalaryByExperienceYears(experienceYears);
        // Абстрактная формула рекомендованной зарплаты...
        return Math.round(
                Math.max(
                        (averageSalaryForLevel + averageSalaryForExperienceYears + currentSalary) / 3.0,
                        currentSalary * 1.05
                )
        );
    }
}
