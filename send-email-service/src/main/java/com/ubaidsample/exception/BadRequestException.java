package com.ubaidsample.exception;

import lombok.Getter;

@Getter
public class BadRequestException extends RuntimeException implements LocalizableException {

    private final String messageKey;
    private final Object[] args;

    public BadRequestException(String messageKey, Object... args) {
        this.messageKey = messageKey;
        this.args = args;
    }
}