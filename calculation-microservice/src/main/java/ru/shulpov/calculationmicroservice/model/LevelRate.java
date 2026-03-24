package ru.shulpov.calculationmicroservice.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "level_rates")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LevelRate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "effective_date")
    private LocalDate effectiveDate;

    @Column(name = "average_salary")
    private Long averageSalary;
}