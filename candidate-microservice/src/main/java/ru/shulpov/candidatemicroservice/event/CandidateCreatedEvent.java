package ru.shulpov.candidatemicroservice.event;

public record CandidateCreatedEvent(
        Long id,
        String name,
        String level,
        Short experienceInYears,
        Long currentSalary
) {

    @Override
    public String toString() {
        return "CandidateCreatedEvent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", level='" + level + '\'' +
                ", experienceInYears=" + experienceInYears +
                ", currentSalary=" + currentSalary +
                '}';
    }
}
