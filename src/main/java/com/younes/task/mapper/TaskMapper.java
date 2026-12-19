package com.younes.task.mapper;

import com.younes.task.domain.CreateTaskRequest;
import com.younes.task.domain.UpdateTaskRequest;
import com.younes.task.domain.dto.CreateTaskRequestDto;
import com.younes.task.domain.dto.TaskDto;
import com.younes.task.domain.dto.UpdateTaskRequestDto;
import com.younes.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);

    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);

    TaskDto toDto(Task task);

}
