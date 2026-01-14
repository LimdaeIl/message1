package com.book.sse.auth.application.service;

import com.book.sse.auth.application.dto.request.SignupRequest;
import com.book.sse.auth.application.dto.response.SignupResponse;
import com.book.sse.auth.domain.exception.AuthErrorCode;
import com.book.sse.auth.domain.exception.AuthException;
import com.book.sse.user.domain.entity.User;
import com.book.sse.user.domain.repository.UserRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j(topic = "AuthService")
@Getter
@RequiredArgsConstructor
@Service
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    @Transactional
    public SignupResponse signup(SignupRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new AuthException(AuthErrorCode.EMAIL_DUPLICATED, request.email());
        }

        User user = User.create(
                request.name(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.zipcode(),
                request.roadAddress(),
                request.jibunAddress(),
                request.detailAddress(),
                request.label()
        );

        User saved = userRepository.save(user);

        return SignupResponse.from(saved);
    }
}
