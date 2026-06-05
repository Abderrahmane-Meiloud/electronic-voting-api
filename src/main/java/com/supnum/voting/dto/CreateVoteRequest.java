package com.supnum.voting.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateVoteRequest {

    @NotNull(message = "User id is required")
    private Long userId;

    @NotNull(message = "Election id is required")
    private Long electionId;

    @NotNull(message = "Candidate id is required")
    private Long candidateId;
}
