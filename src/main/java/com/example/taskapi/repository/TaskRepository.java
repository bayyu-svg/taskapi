package com.example.taskapi.repository;
import com.example.taskapi.model.Task;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
    // Custom query otomatis untuk memfilter data yang belum di-soft-delete
    Page<Task> findByIsDeletedFalseAndStatusAndCategoryId(Task.TaskStatus status, UUID categoryId, Pageable pageable);
    Page<Task> findByIsDeletedFalseAndStatus(Task.TaskStatus status, Pageable pageable);
    Page<Task> findByIsDeletedFalseAndCategoryId(UUID categoryId, Pageable pageable);
    Page<Task> findByIsDeletedFalse(Pageable pageable);
}