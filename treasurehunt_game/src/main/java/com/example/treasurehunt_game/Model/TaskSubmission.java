package com.example.treasurehunt_game.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "task_submissions", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"team_id", "task_id"})
})
public class TaskSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "team_id", nullable = false)
    private String teamId;

    @Column(name = "task_id", nullable = false)
    private String taskId;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @Column
    private Boolean correct;

    @Column(name = "points_earned")
    private Integer pointsEarned;

    // Constructors
    public TaskSubmission() {
        this.submittedAt = LocalDateTime.now();
    }

    public TaskSubmission(String teamId, String taskId, Boolean correct, Integer pointsEarned) {
        this();
        this.teamId = teamId;
        this.taskId = taskId;
        this.correct = correct;
        this.pointsEarned = pointsEarned;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }

    public String getTaskId() { return taskId; }
    public void setTaskId(String taskId) { this.taskId = taskId; }

    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

    public Boolean getCorrect() { return correct; }
    public void setCorrect(Boolean correct) { this.correct = correct; }

    public Integer getPointsEarned() { return pointsEarned; }
    public void setPointsEarned(Integer pointsEarned) { this.pointsEarned = pointsEarned; }
}
