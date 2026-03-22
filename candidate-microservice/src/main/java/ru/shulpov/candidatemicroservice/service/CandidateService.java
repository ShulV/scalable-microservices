package ru.shulpov.candidatemicroservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shulpov.candidatemicroservice.dto.CreateCandidateRequest;
import ru.shulpov.candidatemicroservice.event.CandidateCreatedEvent;
import ru.shulpov.candidatemicroservice.event_publisher.CandidateEventPublisher;
import ru.shulpov.candidatemicroservice.model.Candidate;
import ru.shulpov.candidatemicroservice.repository.CandidateRepository;

@Slf4j
@Service
public class CandidateService {
    private final CandidateRepository candidateRepository;
    private final CandidateEventPublisher candidateEventPublisher;


    public CandidateService(CandidateRepository candidateRepository, CandidateEventPublisher candidateEventPublisher) {
        this.candidateRepository = candidateRepository;
        this.candidateEventPublisher = candidateEventPublisher;
    }

    @Transactional
    public void createCandidate(CreateCandidateRequest request) {
        Candidate candidate = candidateRepository.save(Candidate.builder()
                .name(request.name())
                .level(request.level())
                .experienceInYears(request.experienceInYears())
                .currentSalary(request.currentSalary())
                .build());
        candidateEventPublisher.publishCandidateCreated(
                new CandidateCreatedEvent(
                        candidate.getId(),
                        candidate.getName(),
                        candidate.getLevel().name(),
                        candidate.getExperienceInYears(),
                        candidate.getCurrentSalary()));
    }
}
