package com.book.sse.user.domain.exception;


import com.book.sse.common.exception.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum UserErrorCode implements ErrorCode {

    USER_INVALID(HttpStatus.BAD_REQUEST, "회원: 잘못된 회원 정보입니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "회원: 회원 정보를 찾을 수 없습니다."),
    USER_DELETED(HttpStatus.BAD_REQUEST, "회원: 해당 회원은 삭제되었습니다."),
    USER_IS_LOCKED(HttpStatus.FORBIDDEN, "회원: 잠금/비활성화된 회원입니다."),

    // 비밀번호/이메일 '변경'은 회원 도메인에서 다룰 수 있음(인증과 분리)
    PASSWORD_SAME_BEFORE(HttpStatus.BAD_REQUEST, "비밀번호: 이전 비밀번호와 동일한 비밀번호 입니다."),
    PASSWORD_INVALID(HttpStatus.BAD_REQUEST, "비밀번호: 비밀번호 형식이 올바르지 않습니다."),
    PASSWORD_INCORRECT(HttpStatus.BAD_REQUEST, "비밀번호: 비밀번호가 틀립니다."),
    PASSWORD_NULL(HttpStatus.BAD_REQUEST, "비밀번호: 비밀번호 입력은 필수입니다."),

    EMAIL_DUPLICATED(HttpStatus.CONFLICT, "이메일: 이미 사용 중인 이메일입니다."),
    EMAIL_SAME_BEFORE(HttpStatus.CONFLICT, "이메일: 이전 이메일과 동일한 이메일 입니다."),
    EMAIL_INVALID(HttpStatus.BAD_REQUEST, "이메일: 이메일 형식이 올바르지 않습니다."),
    EMAIL_NULL(HttpStatus.BAD_REQUEST, "이메일: 이메일 입력은 필수 입니다."),
    EMAIL_NOT_FOUND(HttpStatus.NOT_FOUND, "이메일: 이메일을 찾을 수 없습니다."),

    ADDRESS_NOT_FOUND(HttpStatus.NOT_FOUND, "주소: 회원 주소를 찾을 수 없습니다."),
    ADDRESS_LAST_CANNOT_DELETE(HttpStatus.BAD_REQUEST, "주소: 회원 주소는 최소 1개 이상이어야만 합니다.");

    private final HttpStatus status;
    private final String message;

    @Override public HttpStatus status() { return status; }
    @Override public String message() { return message; }
}