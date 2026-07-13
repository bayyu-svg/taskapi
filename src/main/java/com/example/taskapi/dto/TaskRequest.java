package com.example.taskapi.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TaskRequest { // Tambahkan kata public
    @NotBlank(message = "Title wajib diisi")
    @Size(max = 100, message = "Maksimal 100 karakter")
    private String title;

    private String description;

    @NotNull(message = "CategoryId wajib diisi")
    private UUID categoryId;

    private String status;
    private LocalDateTime dueDate;
}