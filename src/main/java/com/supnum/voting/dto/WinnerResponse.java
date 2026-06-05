package com.supnum.voting.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WinnerResponse {

    private Long electionId;

    private Long winnerCandidateId;

    private String winnerName;

    private long votes;

    private String message;
}
