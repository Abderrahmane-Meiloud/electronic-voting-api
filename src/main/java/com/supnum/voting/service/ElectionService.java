package com.supnum.voting.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.supnum.voting.dto.CreateElectionRequest;
import com.supnum.voting.dto.ElectionResponse;
import com.supnum.voting.dto.UpdateElectionRequest;
import com.supnum.voting.entity.Election;
import com.supnum.voting.exception.ElectionNotFoundException;
import com.supnum.voting.repository.ElectionRepository;

@Service
public class ElectionService {

    private final ElectionRepository electionRepository;

    public ElectionService(ElectionRepository electionRepository) {
        this.electionRepository = electionRepository;
    }

    public ElectionResponse createElection(CreateElectionRequest request) {
        validateDates(request.getStartDate(), request.getEndDate());

        Election election = new Election();
        election.setTitle(request.getTitle());
        election.setDescription(request.getDescription());
        election.setStartDate(request.getStartDate());
        election.setEndDate(request.getEndDate());
        election.setActive(request.isActive());

        return toResponse(electionRepository.save(election));
    }

    public List<ElectionResponse> getAllElections() {
        return electionRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ElectionResponse getElectionById(Long id) {
        Election election = findElection(id);
        return toResponse(election);
    }

    public ElectionResponse updateElection(Long id, UpdateElectionRequest request) {
        validateDates(request.getStartDate(), request.getEndDate());

        Election election = findElection(id);
        election.setTitle(request.getTitle());
        election.setDescription(request.getDescription());
        election.setStartDate(request.getStartDate());
        election.setEndDate(request.getEndDate());
        election.setActive(request.isActive());

        return toResponse(electionRepository.save(election));
    }

    public void deleteElection(Long id) {
        if (!electionRepository.existsById(id)) {
            throw new ElectionNotFoundException(id);
        }

        electionRepository.deleteById(id);
    }

    private Election findElection(Long id) {
        return electionRepository.findById(id)
                .orElseThrow(() -> new ElectionNotFoundException(id));
    }

    private void validateDates(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate) {
        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
    }

    private ElectionResponse toResponse(Election election) {
        return new ElectionResponse(
                election.getId(),
                election.getTitle(),
                election.getDescription(),
                election.getStartDate(),
                election.getEndDate(),
                election.isActive(),
                election.getCreatedAt());
    }
}
