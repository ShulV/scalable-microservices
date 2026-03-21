package ru.shulpov.candidatemicroservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shulpov.candidatemicroservice.dto.CreateCandidateRequest;
import ru.shulpov.candidatemicroservice.model.Candidate;
import ru.shulpov.candidatemicroservice.repository.CandidateRepository;

@Service
public class CandidateService {
    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @Transactional
    public void createCandidate(CreateCandidateRequest request) {
        candidateRepository.save(Candidate.builder()
                .name(request.name())
                .level(request.level())
                .experienceInYears(request.experienceInYears())
                .currentSalary(request.currentSalary())
                .build());
    }
    //todo kafka CandidateCreatedEvent
}
