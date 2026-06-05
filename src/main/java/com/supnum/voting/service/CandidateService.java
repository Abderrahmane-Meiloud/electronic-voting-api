package com.supnum.voting.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.supnum.voting.dto.CandidateResponse;
import com.supnum.voting.dto.CreateCandidateRequest;
import com.supnum.voting.entity.Candidate;
import com.supnum.voting.entity.Election;
import com.supnum.voting.exception.CandidateNotFoundException;
import com.supnum.voting.exception.ElectionNotFoundException;
import com.supnum.voting.repository.CandidateRepository;
import com.supnum.voting.repository.ElectionRepository;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final ElectionRepository electionRepository;

    public CandidateService(CandidateRepository candidateRepository, ElectionRepository electionRepository) {
        this.candidateRepository = candidateRepository;
        this.electionRepository = electionRepository;
    }

    public CandidateResponse createCandidate(CreateCandidateRequest request) {
        Election election = electionRepository.findById(request.getElectionId())
                .orElseThrow(() -> new ElectionNotFoundException(request.getElectionId()));

        Candidate candidate = new Candidate();
        candidate.setFullName(request.getFullName());
        candidate.setDescription(request.getDescription());
        candidate.setElection(election);

        return toResponse(candidateRepository.save(candidate));
    }

    public List<CandidateResponse> getAllCandidates() {
        return candidateRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CandidateResponse getCandidateById(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new CandidateNotFoundException(id));

        return toResponse(candidate);
    }

    public List<CandidateResponse> getCandidatesByElectionId(Long electionId) {
        if (!electionRepository.existsById(electionId)) {
            throw new ElectionNotFoundException(electionId);
        }

        return candidateRepository.findByElectionId(electionId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void deleteCandidate(Long id) {
        if (!candidateRepository.existsById(id)) {
            throw new CandidateNotFoundException(id);
        }

        candidateRepository.deleteById(id);
    }

    private CandidateResponse toResponse(Candidate candidate) {
        Election election = candidate.getElection();

        return new CandidateResponse(
                candidate.getId(),
                candidate.getFullName(),
                candidate.getDescription(),
                election.getId(),
                election.getTitle(),
                candidate.getCreatedAt());
    }
}
