package com.younes.task.service;

import com.younes.task.domain.CreateTaskRequest;
import com.younes.task.domain.UpdateTaskRequest;
import com.younes.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    Task createTask(CreateTaskRequest request);

    List<Task> listTasks();

    Task updateTask(UUID taskId, UpdateTaskRequest request);

    void deleteTask(UUID taskId);
}
