package com.mstar.scouting_team_management_backend.repository;

import com.mstar.scouting_team_management_backend.entity.Leader;
import com.mstar.scouting_team_management_backend.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaderRepository extends JpaRepository<Leader, Long> {

    List<Leader> findByTeam(Team team);
}
