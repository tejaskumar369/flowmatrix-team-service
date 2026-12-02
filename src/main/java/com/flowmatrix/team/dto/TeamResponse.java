package com.flowmatrix.team.dto;

import java.time.LocalDateTime;

public record TeamResponse(

        Long id,
        String name,
        String description,
        Long ownerId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}