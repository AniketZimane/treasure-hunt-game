package com.example.treasurehunt_game.Services;


import com.example.treasurehunt_game.Model.Team;
import com.example.treasurehunt_game.Repo.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TeamService {
    @Autowired
    private TeamRepository teamRepository;

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Optional<Team> getTeamByTeamId(String teamId) {
        return teamRepository.findByTeamId(teamId);
    }

    public Optional<Team> authenticate(String teamId, String password) {
        return teamRepository.findByTeamIdAndPassword(teamId, password);
    }

    public Team saveTeam(Team team) {
        return teamRepository.save(team);
    }

    public void updateTeam(Team team) {
        teamRepository.save(team);
    }
}
