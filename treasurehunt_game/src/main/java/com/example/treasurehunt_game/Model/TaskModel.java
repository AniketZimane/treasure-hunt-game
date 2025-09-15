package com.example.treasurehunt_game.Model;

import jakarta.persistence.*;

@Entity
public class TaskModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "taskModel_sequence")
    @SequenceGenerator(name = "taskModel_seq")
    Integer id;
    String testId;
    String quizdis;
    String quizPassKey;
    String answer;
    String teamId;
    String status;

    public TaskModel() {
    }

    public TaskModel(Integer id, String testId, String quizdis, String quizPassKey, String answer, String teamId, String status) {
        this.id = id;
        this.testId = testId;
        this.quizdis = quizdis;
        this.quizPassKey = quizPassKey;
        this.answer = answer;
        this.teamId = teamId;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTestId() {
        return testId;
    }

    public void setTestId(String testId) {
        this.testId = testId;
    }

    public String getQuizdis() {
        return quizdis;
    }

    public void setQuizdis(String quizdis) {
        this.quizdis = quizdis;
    }

    public String getQuizPassKey() {
        return quizPassKey;
    }

    public void setQuizPassKey(String quizPassKey) {
        this.quizPassKey = quizPassKey;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "TaskModel{" +
                "id=" + id +
                ", testId='" + testId + '\'' +
                ", quizdis='" + quizdis + '\'' +
                ", quizPassKey='" + quizPassKey + '\'' +
                ", answer='" + answer + '\'' +
                ", teamId='" + teamId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
