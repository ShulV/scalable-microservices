package ru.shulpov.calculationmicroservice.event;

public record CandidateCreatedEvent(
        Long candidateId,
        String name,
        String level,
        Short experienceInYears,
        Long currentSalary
) {}
