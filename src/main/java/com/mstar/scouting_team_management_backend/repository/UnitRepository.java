package com.mstar.scouting_team_management_backend.repository;

import com.mstar.scouting_team_management_backend.entity.Team;
import com.mstar.scouting_team_management_backend.entity.Unit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {

    List<Unit> findByTeam(Team team);
}
