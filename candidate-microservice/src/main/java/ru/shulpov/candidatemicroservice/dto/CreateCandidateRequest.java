package ru.shulpov.candidatemicroservice.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import ru.shulpov.candidatemicroservice.enumerated.CandidateLevel;

public record CreateCandidateRequest(
        @NotBlank(message = "Name must not be blank")
        String name,

        @NotNull(message = "Level must not be null")
        CandidateLevel level,

        @NotNull(message = "Experience in years must not be null")
        @PositiveOrZero(message = "Experience in years must be zero or positive")
        Short experienceInYears,

        @NotNull(message = "Current salary must not be null")
        @PositiveOrZero(message = "Current salary must be zero or positive")
        Long currentSalary
) {
}
