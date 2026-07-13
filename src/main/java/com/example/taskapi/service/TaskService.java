package com.example.taskapi.service;

import com.example.taskapi.dto.TaskRequest;
import com.example.taskapi.dto.TaskResponse;
import org.springframework.data.domain.Page;
import java.util.UUID;

public interface TaskService {
    TaskResponse createTask(TaskRequest request);
    Page<TaskResponse> getAllTasks(String status, UUID categoryId, int page, int pageSize);
    TaskResponse getTaskById(UUID id);
    TaskResponse updateTask(UUID id, TaskRequest request);
    TaskResponse updateStatus(UUID id, String status);
    void softDeleteTask(UUID id);
}