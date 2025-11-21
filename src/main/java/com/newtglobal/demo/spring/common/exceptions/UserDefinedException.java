package com.newtglobal.demo.spring.common.exceptions;

public class UserDefinedException extends Exception{
    public UserDefinedException(String exceptionMsg) {
        super(exceptionMsg);
    }
}
