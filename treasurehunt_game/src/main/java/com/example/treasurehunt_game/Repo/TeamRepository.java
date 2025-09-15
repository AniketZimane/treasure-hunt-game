package com.example.treasurehunt_game.Repo;


import com.example.treasurehunt_game.Model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByTeamId(String teamId);
    Optional<Team> findByTeamIdAndPassword(String teamId, String password);
}

