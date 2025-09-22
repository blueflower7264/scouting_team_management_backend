package com.mstar.scouting_team_management_backend.repository;

import com.mstar.scouting_team_management_backend.entity.Team;
import com.mstar.scouting_team_management_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByUser(User user);
}
