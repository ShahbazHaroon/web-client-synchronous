package com.ubaidsample.exception;

import lombok.Getter;

@Getter
public class LeaveRequestException extends RuntimeException implements LocalizableException {

    private final String messageKey;
    private final Object[] args;

    public LeaveRequestException(String messageKey, Object... args) {
        this.messageKey = messageKey;
        this.args = args;
    }
}