package com.example.taskapi.service;

import com.example.taskapi.dto.CategoryRequest;
import com.example.taskapi.model.Category;
import java.util.List;

public interface CategoryService {
    // Kontrak untuk membuat kategori baru (POST /api/categories)
    Category createCategory(CategoryRequest request);

    // Kontrak untuk mengambil seluruh daftar kategori (GET /api/categories)
    List<Category> getAllCategories();
}