package com.book.sse.auth.application.dto.response;

import com.book.sse.user.domain.entity.User;

public record SignupResponse(
        Long userId,
        String email,
        String name
) {

    public static SignupResponse from(User user) {
        return new SignupResponse(
                user.getId(),
                user.getEmail(),
                user.getName()
        );
    }
}
