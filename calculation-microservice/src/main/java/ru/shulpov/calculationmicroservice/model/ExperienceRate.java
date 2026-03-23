package ru.shulpov.calculationmicroservice.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "experience_rates")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperienceRate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "experience_years")
    private Short experienceYears;

    @Column(name = "effective_date")
    private LocalDate effectiveDate;

    @Column(name = "average_salary")
    private Long averageSalary;

}
