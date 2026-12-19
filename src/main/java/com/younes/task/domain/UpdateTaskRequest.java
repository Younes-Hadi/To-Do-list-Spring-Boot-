package com.younes.task.domain;

import com.younes.task.domain.entity.TaskPriority;
import com.younes.task.domain.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority
) {

}
