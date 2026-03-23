package ru.shulpov.calculationmicroservice.event;

public record CalculationFinishedEvent(Long id,
                                       String name,
                                       String level,
                                       Short experienceInYears,
                                       Long currentSalary,
                                       Long recommendedSalary) {
    @Override
    public String toString() {
        return "CalculationFinishedEvent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", level='" + level + '\'' +
                ", experienceInYears=" + experienceInYears +
                ", currentSalary=" + currentSalary +
                ", recommendedSalary=" + recommendedSalary +
                '}';
    }
}
