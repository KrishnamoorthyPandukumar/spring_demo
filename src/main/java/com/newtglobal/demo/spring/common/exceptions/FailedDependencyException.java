package com.newtglobal.demo.spring.common.exceptions;

public class FailedDependencyException extends RuntimeException{
    public FailedDependencyException(String message) {
        super(message);
    }
}
