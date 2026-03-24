package ru.shulpov.candidatemicroservice.event;

public record CandidateCreatedEvent(
        Long candidateId,
        String name,
        String level,
        Short experienceInYears,
        Long currentSalary
) {

    @Override
    public String toString() {
        return "CandidateCreatedEvent{" +
                "candidateId=" + candidateId +
                ", name='" + name + '\'' +
                ", level='" + level + '\'' +
                ", experienceInYears=" + experienceInYears +
                ", currentSalary=" + currentSalary +
                '}';
    }
}
