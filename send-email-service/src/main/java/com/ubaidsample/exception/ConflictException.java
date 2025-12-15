package com.ubaidsample.exception;

import lombok.Getter;

@Getter
public class ConflictException extends RuntimeException implements LocalizableException {

    private final String messageKey;
    private final Object[] args;

    public ConflictException(String messageKey, Object... args) {
        this.messageKey = messageKey;
        this.args = args;
    }
}