package com.book.sse.auth.presentation;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.book.sse.auth.application.dto.request.SignupRequest;
import com.book.sse.auth.application.dto.response.SignupResponse;
import com.book.sse.auth.application.service.AuthService;
import com.book.sse.common.exception.GlobalExceptionHandler;
import com.book.sse.common.jwt.JwtTokenProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(GlobalExceptionHandler.class)
@DisplayName("Controller - 회원가입")
class SignupControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    AuthService authService;

    @MockitoBean
    JwtTokenProvider jwtTokenProvider;

    @Test
    @DisplayName("회원가입(성공) - 정상 요청이면 200")
    void signup_ok() throws Exception {
        // given
        SignupRequestBody body = new SignupRequestBody(
                "kim",
                "kim@test.com",
                "Abcd!234",
                "12345",
                "서울시 강남구 테헤란로 1",
                "서울시 강남구 역삼동 1",
                "101동 202호",
                "집"
        );

        given(authService.signup(any()))
                .willReturn(new SignupResponse(1L, "kim@test.com", "kim"));

        // when & then
        mockMvc.perform(post("/api/v1/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.userId").value(1L))
                .andExpect(jsonPath("$.data.email").value("kim@test.com"))
                .andExpect(jsonPath("$.data.name").value("kim"));
    }

    @Test
    @DisplayName("회원가입(실패) - 이메일이 잘못되면 400 + validation 에러 구조 검증")
    void signup_invalid_email_400() throws Exception {
        // 실제 DTO 사용 권장
        SignupRequest body = new SignupRequest(
                "kim",
                "not-an-email",
                "Abcd!234",
                "12345",
                "서울시 강남구 테헤란로 1",
                "서울시 강남구 역삼동 1",
                "101동 202호",
                "집"
        );

        mockMvc.perform(post("/api/v1/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value("Bad Request"))
                .andExpect(jsonPath("$.detail").exists())
                .andExpect(jsonPath("$.instance").value("/api/v1/auth/signup"));

    }

    @Test
    @DisplayName("회원가입 - 정상 요청이면 200")
    void signup_ok_print() throws Exception {
        given(authService.signup(any()))
                .willReturn(new SignupResponse(1L, "kim@test.com", "kim"));

        String json = """
                {
                  "name": "kim",
                  "email": "kim@test.com",
                  "password": "Abcd!234",
                  "zipcode": "12345",
                  "roadAddress": "서울시 강남구 테헤란로 1",
                  "jibunAddress": "서울시 강남구 역삼동 1",
                  "detailAddress": "101동 202호",
                  "label": "집"
                }
                """;

        mockMvc.perform(post("/api/v1/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.userId").value(1L));
    }

    private record SignupRequestBody(
            String name,
            String email,
            String password,
            String zipcode,
            String roadAddress,
            String jibunAddress,
            String detailAddress,
            String label
    ) {

    }
}
