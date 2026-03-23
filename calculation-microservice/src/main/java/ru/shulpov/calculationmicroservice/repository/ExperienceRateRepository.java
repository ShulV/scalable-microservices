package ru.shulpov.calculationmicroservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.shulpov.calculationmicroservice.model.ExperienceRate;

public interface ExperienceRateRepository extends JpaRepository<ExperienceRate, Long> {

    @Query("SELECT averageSalary FROM ExperienceRate WHERE experienceYears = :experienceYears " +
            "ORDER BY effectiveDate DESC LIMIT 1")
    Long findAverageSalaryByExperienceYears(@Param("experienceYears") Short experienceYears);
}
