package com.supnum.voting.dto;

import java.time.LocalDateTime;

import com.supnum.voting.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;

    private String fullName;

    private String email;

    private Role role;

    private boolean hasVoted;

    private LocalDateTime createdAt;
}
