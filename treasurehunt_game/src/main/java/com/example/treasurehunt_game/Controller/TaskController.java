package com.example.treasurehunt_game.Controller;

import com.example.treasurehunt_game.Model.Task;
import com.example.treasurehunt_game.Model.Team;
import com.example.treasurehunt_game.Repo.TaskRepository;
import com.example.treasurehunt_game.Repo.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TeamRepository teamRepository;

    // Get all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get task by ID (now using String)
    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable String taskId) {
        return taskRepository.findByTaskId(taskId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Check if team has completed a task
    @GetMapping("/{taskId}/status/{teamId}")
    public ResponseEntity<?> checkTaskStatus(@PathVariable String taskId, @PathVariable String teamId) {
        Optional<Team> teamOpt = teamRepository.findByTeamId(teamId);

        if (teamOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Team team = teamOpt.get();
        boolean completed = team.getTasksCompleted() != null &&
                team.getTasksCompleted().contains(taskId);

        return ResponseEntity.ok(Map.of("completed", completed));
    }

    // Submit an answer for a task
    @PostMapping("/{taskId}/submit")
    public ResponseEntity<?> submitAnswer(@PathVariable String taskId, @RequestBody AnswerRequest answerRequest) {
        Optional<Task> taskOpt = taskRepository.findByTaskId(taskId);
        Optional<Team> teamOpt = teamRepository.findByTeamId(answerRequest.getTeamId());

        if (taskOpt.isEmpty() || teamOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid team or task"));
        }

        Task task = taskOpt.get();
        Team team = teamOpt.get();

        boolean correct = task.getAnswer().equalsIgnoreCase(answerRequest.getAnswer().trim());

        if (correct) {
            int newScore = (team.getTotalPoints() == null ? 0 : team.getTotalPoints()) + task.getPoints();
            team.setTotalPoints(newScore);

            // Initialize tasksCompleted if null
            if (team.getTasksCompleted() == null) {
                team.setTasksCompleted(new HashSet<>()); // Use HashSet if Team.tasksCompleted is Set<String>
            }

            // Add taskId only if not already present
            team.getTasksCompleted().add(taskId.toString());

            teamRepository.save(team);

            return ResponseEntity.ok(Map.of(
                    "correct", true,
                    "newScore", newScore
            ));
        } else {
            return ResponseEntity.ok(Map.of(
                    "correct", false,
                    "message", "Incorrect answer"
            ));
        }
    }


    // Inner class for answer request payload
    public static class AnswerRequest {
        private String teamId;
        private String answer;

        public String getTeamId() { return teamId; }
        public void setTeamId(String teamId) { this.teamId = teamId; }
        public String getAnswer() { return answer; }
        public void setAnswer(String answer) { this.answer = answer; }
    }
}
