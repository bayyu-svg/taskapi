package com.example.taskapi.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;
import com.example.taskapi.model.Task;

@Data
public class TaskResponse {
    private UUID id;
    private String title;
    private String description;
    private UUID categoryId;
    private String categoryName; // Menampilkan Nama Kategori sesuai soal
    private String status;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TaskResponse(Task task) {
        this.id = task.getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.categoryId = task.getCategory().getId();
        this.categoryName = task.getCategory().getName();
        this.status = task.getStatus().name();
        this.dueDate = task.getDueDate();
        this.createdAt = task.getCreatedAt();
        this.updatedAt = task.getUpdatedAt();
    }
}