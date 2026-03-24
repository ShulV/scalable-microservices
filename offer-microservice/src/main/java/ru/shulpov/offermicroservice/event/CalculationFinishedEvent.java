package ru.shulpov.offermicroservice.event;

public record CalculationFinishedEvent(Long candidateId,
                                       String name,
                                       String level,
                                       Short experienceInYears,
                                       Long currentSalary,
                                       Long recommendedSalary) {
    @Override
    public String toString() {
        return "CalculationFinishedEvent{" +
                "candidateId=" + candidateId +
                ", name='" + name + '\'' +
                ", level='" + level + '\'' +
                ", experienceInYears=" + experienceInYears +
                ", currentSalary=" + currentSalary +
                ", recommendedSalary=" + recommendedSalary +
                '}';
    }
}