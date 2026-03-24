package ru.shulpov.calculationmicroservice.repository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.shulpov.calculationmicroservice.model.LevelRate;

public interface LevelRateRepository extends JpaRepository<LevelRate, Long> {

    @Cacheable(cacheNames = "level-average-salary", key = "#name")
    @Query("SELECT averageSalary FROM LevelRate WHERE name = :name ORDER BY effectiveDate DESC LIMIT 1")
    Long findAverageSalaryByName(@Param("name") String name);
}
