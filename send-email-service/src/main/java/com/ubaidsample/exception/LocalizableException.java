package com.ubaidsample.exception;

public interface LocalizableException {

    String getMessageKey();
    Object[] getArgs();
}