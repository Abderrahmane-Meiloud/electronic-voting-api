package com.supnum.voting.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoteResponse {

    private Long id;

    private Long userId;

    private String voterName;

    private Long electionId;

    private String electionTitle;

    private Long candidateId;

    private String candidateName;

    private LocalDateTime votedAt;
}
