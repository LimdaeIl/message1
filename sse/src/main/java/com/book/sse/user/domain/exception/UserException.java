package com.book.sse.user.domain.exception;

import com.book.sse.common.exception.AppException;

public class UserException extends AppException {

    public UserException(UserErrorCode code) {
        super(code);
    }

    public UserException(UserErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

}
