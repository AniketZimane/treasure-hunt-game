package com.example.treasurehunt_game.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "teams")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "team_id", unique = true, nullable = false)
    private String teamId;

    @Column(name = "team_name", nullable = false)
    private String teamName;

    @Column(nullable = false)
    private String password;

    @Column(name = "total_points")
    private Integer totalPoints = 0;

    @ElementCollection
    @CollectionTable(name = "team_completed_tasks", joinColumns = @JoinColumn(name = "team_id"))
    @Column(name = "task_id")
    private Set<String> tasksCompleted = new HashSet<>();

    @Column(name = "last_activity")
    private LocalDateTime lastActivity;

    @Column(name = "is_active")
    private Boolean isActive = true;

    // Constructors
    public Team() {
        this.lastActivity = LocalDateTime.now();
    }

    public Team(String teamId, String teamName, String password) {
        this();
        this.teamId = teamId;
        this.teamName = teamName;
        this.password = password;
    }

    // Methods
    public void addCompletedTask(String taskId) {
        this.tasksCompleted.add(taskId);
        this.lastActivity = LocalDateTime.now();
    }

    public boolean hasCompletedTask(String taskId) {
        return this.tasksCompleted.contains(taskId);
    }

    public void addPoints(Integer points) {
        this.totalPoints += points;
        this.lastActivity = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Integer getTotalPoints() { return totalPoints; }
    public void setTotalPoints(Integer totalPoints) { this.totalPoints = totalPoints; }

    public Set<String> getTasksCompleted() { return tasksCompleted; }
    public void setTasksCompleted(Set<String> tasksCompleted) { this.tasksCompleted = tasksCompleted; }

    public LocalDateTime getLastActivity() { return lastActivity; }
    public void setLastActivity(LocalDateTime lastActivity) { this.lastActivity = lastActivity; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}
