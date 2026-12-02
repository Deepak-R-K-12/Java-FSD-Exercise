package com.common;

import java.time.LocalDateTime;

public record ApiResponse<T>(
    Boolean success,
    String message,
    T data,
    LocalDateTime timestamp  
) {
    public static <T> ApiResponse<T> success(String message,T data){
        return new ApiResponse<>(true,message,data,LocalDateTime.now());
    }
}
