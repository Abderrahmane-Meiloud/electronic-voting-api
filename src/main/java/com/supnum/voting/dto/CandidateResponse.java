package com.supnum.voting.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidateResponse {

    private Long id;

    private String fullName;

    private String description;

    private Long electionId;

    private String electionTitle;

    private LocalDateTime createdAt;
}
