package com.example.taskapi.service;

import com.example.taskapi.dto.CategoryRequest;
import com.example.taskapi.model.Category;
import com.example.taskapi.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    // Inject repository menggunakan annotation @RequiredArgsConstructor dari Lombok
    private final CategoryRepository categoryRepository;

    @Override
    public Category createCategory(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName()); // Mengambil string nama dari request input
        
        // Simpan ke database menggunakan JPA Repository
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        // Mengambil semua data kategori dari database tanpa filter
        return categoryRepository.findAll();
    }
}