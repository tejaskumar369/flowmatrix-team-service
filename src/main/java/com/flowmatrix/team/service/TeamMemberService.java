package com.flowmatrix.team.service;

import com.flowmatrix.team.dto.TeamMemberRequest;
import com.flowmatrix.team.dto.TeamMemberResponse;
import com.flowmatrix.team.entity.TeamMember;
import com.flowmatrix.team.exception.ResourceNotFoundException;
import com.flowmatrix.team.repository.TeamMemberRepository;
import com.flowmatrix.team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TeamMemberService {

    private final TeamMemberRepository teamMemberRepository;
    private final TeamRepository teamRepository;

    public TeamMemberResponse addMember(Long teamId, TeamMemberRequest request) {

        if (!teamRepository.existsById(teamId)) {
            throw new ResourceNotFoundException(
                    "Team not found with ID: " + teamId
            );
        }

        if (teamMemberRepository.existsByTeamIdAndUserId(
                teamId, request.userId())) {
            throw new IllegalArgumentException(
                    "User is already a member of this team"
            );
        }

        TeamMember member = TeamMember.builder()
                .teamId(teamId)
                .userId(request.userId())
                .role(request.role())
                .build();

        return mapToResponse(teamMemberRepository.save(member));
    }

    @Transactional(readOnly = true)
    public List<TeamMemberResponse> getTeamMembers(Long teamId) {

        if (!teamRepository.existsById(teamId)) {
            throw new ResourceNotFoundException(
                    "Team not found with ID: " + teamId
            );
        }

        return teamMemberRepository.findByTeamId(teamId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public void removeMember(Long teamId, Long userId) {

        if (!teamRepository.existsById(teamId)) {
            throw new ResourceNotFoundException(
                    "Team not found with ID: " + teamId
            );
        }

        TeamMember member = teamMemberRepository
                .findByTeamIdAndUserId(teamId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Team member not found"
                        ));

        teamMemberRepository.delete(member);
    }

    private TeamMemberResponse mapToResponse(TeamMember member) {

        return new TeamMemberResponse(
                member.getId(),
                member.getTeamId(),
                member.getUserId(),
                member.getRole(),
                member.getJoinedAt()
        );
    }
}