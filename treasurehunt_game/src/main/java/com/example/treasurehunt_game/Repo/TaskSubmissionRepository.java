package com.example.treasurehunt_game.Repo;

import com.example.treasurehunt_game.Model.TaskSubmission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskSubmissionRepository extends JpaRepository<TaskSubmission,Integer> {
}
