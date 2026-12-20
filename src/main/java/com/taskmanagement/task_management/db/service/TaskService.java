package com.taskmanagement.task_management.db.service;

import com.taskmanagement.task_management.api.Priority;
import com.taskmanagement.task_management.api.Status;
import com.taskmanagement.task_management.db.entity.TaskEntity;
import com.taskmanagement.task_management.db.repository.TaskRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(final TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

@PostConstruct
    private void generateRadomTask(){
        TaskEntity taskEntity = new TaskEntity();

        taskEntity.setTitle("Aula de promoção");
        taskEntity.setDescription("Texto teste para verificar se o banco de dados " +
                "esta guardando as informações corretamente");
        taskEntity.setStatus(Status.Ready);
        taskEntity.setPriority(Priority.High);
        taskEntity.setUpdatedOn(Instant.now());
        taskEntity.setExpireOn(Instant.now());
        taskEntity.setCreatedOn(Instant.now());

        saveTask(taskEntity);

    }



    public void saveTask (final TaskEntity taskEntity){
        taskRepository.save(new TaskEntity());
    }
}
