package ru.shulpov.candidatemicroservice.model;

import jakarta.persistence.*;
import lombok.*;
import ru.shulpov.candidatemicroservice.enumerated.CandidateLevel;

@Entity
@Table(name = "candidate")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "level")
    @Enumerated(EnumType.ORDINAL)
    private CandidateLevel level;

    @Column(name = "experience_in_years")
    private Short experienceInYears;

    @Column(name = "current_salary")
    private Long currentSalary;
}
