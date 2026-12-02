package com.flowmatrix.team.repository;

import com.flowmatrix.team.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {

    List<Team> findByOwnerId(Long ownerId);

    List<Team> findByNameContainingIgnoreCase(String name);
}