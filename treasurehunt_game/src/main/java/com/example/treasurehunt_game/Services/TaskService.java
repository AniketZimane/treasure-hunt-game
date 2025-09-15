package com.example.treasurehunt_game.Services;


import com.example.treasurehunt_game.Model.Task;
import com.example.treasurehunt_game.Repo.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskByTaskId(String taskId) {
        return taskRepository.findByTaskId(taskId);
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }
}
