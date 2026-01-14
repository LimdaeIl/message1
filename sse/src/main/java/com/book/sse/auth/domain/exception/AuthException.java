package com.book.sse.auth.domain.exception;

import com.book.sse.common.exception.AppException;

public class AuthException extends AppException {

    public AuthException(AuthErrorCode code) {
        super(code);
    }

    public AuthException(AuthErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

}
