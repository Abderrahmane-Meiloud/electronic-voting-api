package com.supnum.voting.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoteMessageResponse {

    private String message;

    private Long userId;

    private Long electionId;

    private Long candidateId;
}
