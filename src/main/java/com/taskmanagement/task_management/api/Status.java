package com.taskmanagement.task_management.api;

public enum Status {

    Done("CONCLUÍDO"),
    Ready("A FAZER"),
    Progress("EM PROGRESSO");

    private String description;

    Status (String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
