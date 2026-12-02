package com.flowmatrix.team.service;

import com.flowmatrix.team.dto.TeamRequest;
import com.flowmatrix.team.dto.TeamResponse;
import com.flowmatrix.team.entity.Team;
import com.flowmatrix.team.exception.ResourceNotFoundException;
import com.flowmatrix.team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TeamService {

    private final TeamRepository teamRepository;

    public TeamResponse createTeam(TeamRequest request) {

        Team team = Team.builder()
                .name(request.name())
                .description(request.description())
                .ownerId(request.ownerId())
                .build();

        return mapToResponse(teamRepository.save(team));
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> getAllTeams() {

        return teamRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TeamResponse getTeamById(Long id) {

        return mapToResponse(findTeam(id));
    }

    public TeamResponse updateTeam(Long id, TeamRequest request) {

        Team team = findTeam(id);

        team.setName(request.name());
        team.setDescription(request.description());
        team.setOwnerId(request.ownerId());

        return mapToResponse(teamRepository.save(team));
    }

    public void deleteTeam(Long id) {

        Team team = findTeam(id);
        teamRepository.delete(team);
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> getTeamsByOwner(Long ownerId) {

        return teamRepository.findByOwnerId(ownerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> searchTeams(String name) {

        return teamRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Team findTeam(Long id) {

        return teamRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Team not found with ID: " + id
                        ));
    }

    private TeamResponse mapToResponse(Team team) {

        return new TeamResponse(
                team.getId(),
                team.getName(),
                team.getDescription(),
                team.getOwnerId(),
                team.getCreatedAt(),
                team.getUpdatedAt()
        );
    }
}