package com.supnum.voting.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.supnum.voting.dto.CreateElectionRequest;
import com.supnum.voting.dto.ElectionResponse;
import com.supnum.voting.dto.UpdateElectionRequest;
import com.supnum.voting.service.ElectionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/elections")
public class ElectionController {

    private final ElectionService electionService;

    public ElectionController(ElectionService electionService) {
        this.electionService = electionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ElectionResponse createElection(@Valid @RequestBody CreateElectionRequest request) {
        return electionService.createElection(request);
    }

    @GetMapping
    public List<ElectionResponse> getAllElections() {
        return electionService.getAllElections();
    }

    @GetMapping("/{id}")
    public ElectionResponse getElectionById(@PathVariable Long id) {
        return electionService.getElectionById(id);
    }

    @PutMapping("/{id}")
    public ElectionResponse updateElection(@PathVariable Long id, @Valid @RequestBody UpdateElectionRequest request) {
        return electionService.updateElection(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteElection(@PathVariable Long id) {
        electionService.deleteElection(id);
    }
}
