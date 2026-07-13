package com.example.taskapi.dto;

import lombok.*;

@Data
@NoArgsConstructor // Tambahkan ini
@AllArgsConstructor // Menghasilkan konstruktor (boolean, String, T)
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }
}