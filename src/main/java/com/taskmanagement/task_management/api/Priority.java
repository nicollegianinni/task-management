package com.taskmanagement.task_management.api;

public enum Priority {

    High("Prioridade alta"),
    Low("Baixa prioridade"),
    Normal("prioridade normal");

    private String description;

    Priority (String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
