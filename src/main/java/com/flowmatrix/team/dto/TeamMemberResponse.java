package com.flowmatrix.team.dto;

import com.flowmatrix.team.entity.TeamRole;
import java.time.LocalDateTime;

public record TeamMemberResponse(
        Long id,
        Long teamId,
        Long userId,
        TeamRole role,
        LocalDateTime joinedAt
) {
}