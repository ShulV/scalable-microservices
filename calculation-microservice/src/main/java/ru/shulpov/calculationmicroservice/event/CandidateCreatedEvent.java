package ru.shulpov.calculationmicroservice.event;

public record CandidateCreatedEvent(
        Long id,
        String name,
        String level,
        Short experienceInYears,
        Long currentSalary
) {}
