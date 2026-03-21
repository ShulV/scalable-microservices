package ru.shulpov.candidatemicroservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.shulpov.candidatemicroservice.dto.CreateCandidateRequest;
import ru.shulpov.candidatemicroservice.service.CandidateService;

@RestController
public class CandidateController {
    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/candidate")
    public ResponseEntity<Void> createCandidate(@RequestBody CreateCandidateRequest request) {
        candidateService.createCandidate(request);
        return ResponseEntity.ok().build();
    }
}
