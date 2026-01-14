package com.book.sse.auth.application.service;


import com.book.sse.user.domain.entity.User;
import java.lang.reflect.Field;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
final class TestUserFactory {

    static User savedUserWithId(Long id, String name, String email, String password) {
        User user = User.create(
                name,
                email,
                password,
                "12345",
                "서울시 강남구 테헤란로 1",
                "서울시 강남구 역삼동 1",
                "101동 202호",
                "집"
        );

        setId(user, id);
        return user;
    }

    private static void setId(User user, Long id) {
        try {
            Field f = User.class.getDeclaredField("id");
            f.setAccessible(true);
            f.set(user, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
