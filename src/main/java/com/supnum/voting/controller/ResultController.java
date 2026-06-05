package com.supnum.voting.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supnum.voting.dto.ElectionResultsResponse;
import com.supnum.voting.dto.WinnerResponse;
import com.supnum.voting.service.ResultService;

@RestController
@RequestMapping("/api/results")
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    @GetMapping("/election/{electionId}")
    public ElectionResultsResponse getElectionResults(@PathVariable Long electionId) {
        return resultService.getElectionResults(electionId);
    }

    @GetMapping("/election/{electionId}/winner")
    public WinnerResponse getElectionWinner(@PathVariable Long electionId) {
        return resultService.getElectionWinner(electionId);
    }
}
