package com.flowmatrix.team.controller;

import com.flowmatrix.team.dto.TeamMemberRequest;
import com.flowmatrix.team.dto.TeamMemberResponse;
import com.flowmatrix.team.service.TeamMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teams/{teamId}/members")
@RequiredArgsConstructor
public class TeamMemberController {

    private final TeamMemberService teamMemberService;

    @PostMapping
    public ResponseEntity<TeamMemberResponse> addMember(
            @PathVariable Long teamId,
            @Valid @RequestBody TeamMemberRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(teamMemberService.addMember(teamId, request));
    }

    @GetMapping
    public ResponseEntity<List<TeamMemberResponse>> getTeamMembers(
            @PathVariable Long teamId) {

        return ResponseEntity.ok(
                teamMemberService.getTeamMembers(teamId)
        );
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> removeMember(
            @PathVariable Long teamId,
            @PathVariable Long userId) {

        teamMemberService.removeMember(teamId, userId);
        return ResponseEntity.noContent().build();
    }
}