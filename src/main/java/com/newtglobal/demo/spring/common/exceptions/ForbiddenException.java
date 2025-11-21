package com.newtglobal.demo.spring.common.exceptions;

import lombok.Getter;

@Getter
public class ForbiddenException extends RuntimeException{
    private final String responseContent;

    public ForbiddenException(String msg, String responseContent) {
        super(msg);
        this.responseContent = responseContent;
    }

}
