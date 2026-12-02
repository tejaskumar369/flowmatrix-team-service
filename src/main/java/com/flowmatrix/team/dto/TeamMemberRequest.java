package com.flowmatrix.team.dto;

import com.flowmatrix.team.entity.TeamRole;
import jakarta.validation.constraints.NotNull;

public record TeamMemberRequest(

        @NotNull(message = "User ID is required")
        Long userId,

        @NotNull(message = "Role is required")
        TeamRole role

) {
}