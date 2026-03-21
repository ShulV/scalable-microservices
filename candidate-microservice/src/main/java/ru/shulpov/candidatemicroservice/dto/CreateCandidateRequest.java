package ru.shulpov.candidatemicroservice.dto;

import ru.shulpov.candidatemicroservice.enumerated.CandidateLevel;

public record CreateCandidateRequest(String name, CandidateLevel level, Byte experienceInYears, Long currentSalary) {
}
