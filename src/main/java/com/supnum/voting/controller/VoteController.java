package com.supnum.voting.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.supnum.voting.dto.CreateVoteRequest;
import com.supnum.voting.dto.VoteMessageResponse;
import com.supnum.voting.dto.VoteResponse;
import com.supnum.voting.service.VoteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/votes")
public class VoteController {

    private final VoteService voteService;

    public VoteController(VoteService voteService) {
        this.voteService = voteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VoteMessageResponse submitVote(@Valid @RequestBody CreateVoteRequest request) {
        return voteService.submitVote(request);
    }

    @GetMapping
    public List<VoteResponse> getAllVotes() {
        return voteService.getAllVotes();
    }

    @GetMapping("/election/{electionId}")
    public List<VoteResponse> getVotesByElection(@PathVariable Long electionId) {
        return voteService.getVotesByElection(electionId);
    }
}
