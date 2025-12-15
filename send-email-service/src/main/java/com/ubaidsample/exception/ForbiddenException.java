package com.ubaidsample.exception;

import lombok.Getter;

@Getter
public class ForbiddenException extends RuntimeException implements LocalizableException {

    private final String messageKey;
    private final Object[] args;

    public ForbiddenException(String messageKey, Object... args) {
        this.messageKey = messageKey;
        this.args = args;
    }
}