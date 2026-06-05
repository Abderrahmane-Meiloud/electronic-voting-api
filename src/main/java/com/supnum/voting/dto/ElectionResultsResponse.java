package com.supnum.voting.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ElectionResultsResponse {

    private Long electionId;

    private String electionTitle;

    private long totalVotes;

    private List<CandidateResultResponse> results;
}
