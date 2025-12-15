package com.ubaidsample.exception;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
public class NotFoundException extends RuntimeException implements LocalizableException {

    private final String messageKey;
    private final Object[] args;

    public NotFoundException(String messageKey, Object... args) {
        this.messageKey = messageKey;
        this.args = args;
    }
}