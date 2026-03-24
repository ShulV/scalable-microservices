package ru.shulpov.calculationmicroservice.repository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.shulpov.calculationmicroservice.model.ExperienceRate;

public interface ExperienceRateRepository extends JpaRepository<ExperienceRate, Long> {

    @Cacheable(cacheNames = "experience-average-salary", key = "#experienceYears")
    @Query("SELECT averageSalary FROM ExperienceRate WHERE experienceYears = :experienceYears " +
            "ORDER BY effectiveDate DESC LIMIT 1")
    Long findAverageSalaryByExperienceYears(@Param("experienceYears") Short experienceYears);
}
