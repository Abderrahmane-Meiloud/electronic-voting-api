package com.supnum.voting.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateCandidateRequest {

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Election id is required")
    private Long electionId;
}
