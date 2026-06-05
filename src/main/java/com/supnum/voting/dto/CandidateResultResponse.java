package com.supnum.voting.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidateResultResponse {

    private Long candidateId;

    private String candidateName;

    private long votes;

    private double percentage;
}
