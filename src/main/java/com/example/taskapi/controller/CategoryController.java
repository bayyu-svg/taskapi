package com.example.taskapi.controller;

import com.example.taskapi.dto.ApiResponse;
import com.example.taskapi.dto.CategoryRequest;
import com.example.taskapi.model.Category;
import com.example.taskapi.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Mengizinkan akses dari domain luar (CORS)
public class CategoryController {

    private final CategoryService categoryService;

    // POST /api/categories — Membuat kategori baru
    @PostMapping
    public ResponseEntity<ApiResponse<Category>> create(@Valid @RequestBody CategoryRequest request) {
        try {
            Category response = categoryService.createCategory(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Kategori baru berhasil ditambahkan", response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Gagal membuat kategori: " + e.getMessage()));
        }
    }

    // GET /api/categories — Menampilkan seluruh daftar kategori
    @GetMapping
    public ResponseEntity<ApiResponse<List<Category>>> getAll() {
        try {
            List<Category> response = categoryService.getAllCategories();
            return ResponseEntity.ok(ApiResponse.success("Daftar kategori berhasil diambil", response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Gagal mengambil data kategori: " + e.getMessage()));
        }
    }
}