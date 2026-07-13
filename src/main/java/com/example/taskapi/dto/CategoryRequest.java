package com.example.taskapi.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CategoryRequest { // Tambahkan kata public
    @NotBlank(message = "Nama kategori wajib diisi")
    @Size(max = 50, message = "Maksimal 50 karakter")
    private String name;
}