package com.blogapp.BlogApp.dto.response;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String name,
        String email,
        String password,
        LocalDateTime createdAt
) {
}