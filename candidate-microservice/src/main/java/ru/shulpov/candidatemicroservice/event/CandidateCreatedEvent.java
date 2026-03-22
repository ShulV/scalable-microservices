package ru.shulpov.candidatemicroservice.event;

public record CandidateCreatedEvent(
        Long id,
        String name,
        String level,
        Byte experienceInYears,
        Long currentSalary
) {}
