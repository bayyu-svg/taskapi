package com.example.taskapi.service;

import com.example.taskapi.dto.TaskRequest;
import com.example.taskapi.dto.TaskResponse;
import com.example.taskapi.model.*;
import com.example.taskapi.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public TaskResponse createTask(TaskRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("CategoryId tidak ditemukan di database!"));

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCategory(category);
        task.setStatus(Task.TaskStatus.valueOf(request.getStatus()));
        task.setDueDate(request.getDueDate());

        return new TaskResponse(taskRepository.save(task));
    }

    @Override
    public Page<TaskResponse> getAllTasks(String status, UUID categoryId, int page, int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize, Sort.by("createdAt").descending());
        Page<Task> taskPage;

        Task.TaskStatus taskStatus = (status != null) ? Task.TaskStatus.valueOf(status) : null;

        if (taskStatus != null && categoryId != null) {
            taskPage = taskRepository.findByIsDeletedFalseAndStatusAndCategoryId(taskStatus, categoryId, pageable);
        } else if (taskStatus != null) {
            taskPage = taskRepository.findByIsDeletedFalseAndStatus(taskStatus, pageable);
        } else if (categoryId != null) {
            taskPage = taskRepository.findByIsDeletedFalseAndCategoryId(categoryId, pageable);
        } else {
            taskPage = taskRepository.findByIsDeletedFalse(pageable);
        }

        return taskPage.map(TaskResponse::new);
    }

    @Override
    public TaskResponse getTaskById(UUID id) {
        Task task = taskRepository.findById(id)
                .filter(t -> !t.isDeleted()) // Perbaikan: ditambahkan tanda kurung ()
                .orElseThrow(() -> new RuntimeException("Task tidak ditemukan atau sudah dihapus"));
        return new TaskResponse(task);
    }

    @Override
    public TaskResponse updateTask(UUID id, TaskRequest request) {
        Task task = taskRepository.findById(id)
                .filter(t -> !t.isDeleted()) // Perbaikan: ditambahkan tanda kurung ()
                .orElseThrow(() -> new RuntimeException("Task tidak ditemukan"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category tidak ditemukan"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCategory(category);
        task.setStatus(Task.TaskStatus.valueOf(request.getStatus()));
        task.setDueDate(request.getDueDate());

        return new TaskResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponse updateStatus(UUID id, String status) {
        Task task = taskRepository.findById(id)
                .filter(t -> !t.isDeleted()) // Perbaikan: ditambahkan tanda kurung ()
                .orElseThrow(() -> new RuntimeException("Task tidak ditemukan"));

        task.setStatus(Task.TaskStatus.valueOf(status));
        return new TaskResponse(taskRepository.save(task));
    }

    @Override
    public void softDeleteTask(UUID id) {
        Task task = taskRepository.findById(id)
                .filter(t -> !t.isDeleted()) // Perbaikan: ditambahkan tanda kurung ()
                .orElseThrow(() -> new RuntimeException("Task tidak ditemukan"));

        task.setDeleted(true);
        taskRepository.save(task);
    }
}