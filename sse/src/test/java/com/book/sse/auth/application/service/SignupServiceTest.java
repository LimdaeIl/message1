package com.book.sse.auth.application.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

import com.book.sse.auth.application.dto.request.SignupRequest;
import com.book.sse.auth.application.dto.response.SignupResponse;
import com.book.sse.auth.domain.exception.AuthErrorCode;
import com.book.sse.auth.domain.exception.AuthException;
import com.book.sse.user.domain.entity.User;
import com.book.sse.user.domain.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
@DisplayName("Service - 회원가입")
class SignupServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    AuthService authService;

    @Test
    @DisplayName("회원가입(실패) - 이메일이 중복이면 예외 발생")
    void signup_duplicate_email_throws_exception() {
        // given
        SignupRequest request = new SignupRequest(
                "kim",
                "kim@test.com",
                "Abcd!234",
                "12345",
                "서울시 강남구 테헤란로 1",
                "서울시 강남구 역삼동 1",
                "101동 202호",
                "집"
        );

        given(userRepository.existsByEmail(request.email())).willReturn(true);

        // when & then
        assertThatThrownBy(() -> authService.signup(request))
                .isInstanceOf(AuthException.class)
                .extracting("errorCode")
                .isEqualTo(AuthErrorCode.EMAIL_DUPLICATED);
    }

    @Test
    @DisplayName("회원가입(성공) - 정상 가입이면 비밀번호는 암호화되고 저장 후 응답 반환")
    void signup_success() {
        // given
        SignupRequest req = new SignupRequest(
                "kim",
                "kim@test.com",
                "Abcd!234",
                "12345",
                "서울시 강남구 테헤란로 1",
                "서울시 강남구 역삼동 1",
                "101동 202호",
                "집"
        );

        given(userRepository.existsByEmail(req.email())).willReturn(false);
        given(passwordEncoder.encode(req.password())).willReturn("ENCODED_PASSWORD");

        User saved = TestUserFactory.savedUserWithId(
                1L,
                req.name(),
                req.email(),
                "ENCODED_PASSWORD");
        given(userRepository.save(any(User.class))).willReturn(saved);

        // when
        SignupResponse response = authService.signup(req);

        // then
        assertThat(response.userId()).isEqualTo(1L);
        assertThat(response.email()).isEqualTo(req.email());
        assertThat(response.name()).isEqualTo(req.name());

        verify(passwordEncoder).encode(req.password());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void signup_saves_user_with_encoded_password_and_one_address() {
        // given
        SignupRequest request = new SignupRequest(
                "kim",
                "kim@test.com",
                "Abcd!234",
                "12345",
                "서울시 강남구 테헤란로 1",
                "서울시 강남구 역삼동 1",
                "101동 202호",
                "집"
        );

        given(userRepository.existsByEmail(request.email())).willReturn(false);
        given(passwordEncoder.encode(request.password())).willReturn("ENCODED_PASSWORD");

        User saved = TestUserFactory.savedUserWithId(
                1L,
                request.name(),
                request.email(),
                "ENCODED_PASSWORD"
        );
        given(userRepository.save(any(User.class))).willReturn(saved);

        // when
        SignupResponse response = authService.signup(request);

        // then
        assertThat(response.userId()).isEqualTo(1L);

        // then
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());

        User toSave = captor.getValue();
        assertThat(toSave.getPassword()).isEqualTo("ENCODED_PASSWORD");
        assertThat(toSave.getAddresses()).hasSize(1);
        assertThat(toSave.getEmail()).isEqualTo(request.email());

        verify(passwordEncoder).encode(request.password());
    }
}
