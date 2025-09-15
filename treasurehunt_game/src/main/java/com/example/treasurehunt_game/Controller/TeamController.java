package com.example.treasurehunt_game.Controller;

import com.example.treasurehunt_game.Model.Team;
import com.example.treasurehunt_game.Repo.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/teams")
@CrossOrigin(origins = "*")
public class TeamController {

    @Autowired
    private TeamRepository teamRepository;

    // Login endpoint
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<Team> teamOpt = teamRepository.findByTeamId(request.getTeamId());

        if (teamOpt.isEmpty()) {
            return ResponseEntity.status(401).body("Invalid Team ID");
        }

        Team team = teamOpt.get();

        System.out.println("DB Password: [" + team.getPassword() + "]");
        System.out.println("Entered Password: [" + request.getPassword() + "]");

        if (team.getPassword().trim().equals(request.getPassword().trim())) {
            System.out.println("this executed");
            return ResponseEntity.ok(team);
        } else {
            return ResponseEntity.status(401)
                    .body("Invalid Password. DB: [" + team.getPassword() + "] Entered: [" + request.getPassword() + "]");
        }

    }


    // DTO class for login
    public static class LoginRequest {
        private String teamId;
        private String password;

        public String getTeamId() { return teamId; }
        public void setTeamId(String teamId) { this.teamId = teamId; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
