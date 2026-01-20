package com.book.sse.auth.presentation;

import com.book.sse.auth.application.dto.request.SignupRequest;
import com.book.sse.auth.application.dto.response.SignupResponse;
import com.book.sse.auth.application.service.AuthService;
import com.book.sse.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
@RestController
public class AuthController {

    private final AuthService authService;

    // 회원가입
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<SignupResponse>> signup(
            @RequestBody @Valid SignupRequest request) {
        SignupResponse response = authService.signup(request);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    // 로그인


    // 토큰 재발급


    // 이메일 인증

}
