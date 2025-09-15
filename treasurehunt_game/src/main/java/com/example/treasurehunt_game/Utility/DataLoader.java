//package com.example.treasurehunt_game.Utility;
//
//
//import com.example.treasurehunt_game.Model.Task;
//import com.example.treasurehunt_game.Model.Team;
//import com.example.treasurehunt_game.Services.TaskService;
//import com.example.treasurehunt_game.Services.TeamService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//public class DataLoader implements CommandLineRunner {
//    @Autowired
//    private TeamService teamService;
//
//    @Autowired
//    private TaskService taskService;
//
//    @Override
//    public void run(String... args) throws Exception {
//        // Load teams
//        teamService.saveTeam(new Team("team-alpha", "Team Alpha", "alpha123"));
//        teamService.saveTeam(new Team("team-beta", "Team Beta", "beta456"));
//        teamService.saveTeam(new Team("team-gamma", "Team Gamma", "gamma789"));
//        teamService.saveTeam(new Team("team-delta", "Team Delta", "delta012"));
//
//        // Load tasks
//        taskService.saveTask(new Task("task-1", "JavaScript Fundamentals",
//                "What will be the output of: console.log(0.1 + 0.2 === 0.3); in JavaScript?", "false", 5));
//        taskService.saveTask(new Task("task-2", "CSS Selectors",
//                "Which CSS selector has the highest specificity? a) .class b) #id c) tag d) inline", "inline", 5));
//        taskService.saveTask(new Task("task-3", "API Methods",
//                "Which HTTP method is used to create a new resource in a RESTful API?", "post", 5));
//        taskService.saveTask(new Task("task-4", "Database Query",
//                "Which SQL clause is used to filter results from a SELECT statement?", "where", 5));
//        taskService.saveTask(new Task("task-5", "React Components",
//                "In React, which lifecycle method is called after a component is rendered for the first time?", "componentdidmount", 5));
//    }
//}
