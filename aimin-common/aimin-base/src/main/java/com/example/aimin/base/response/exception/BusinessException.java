package com.example.aimin.base.response.exception;


import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class BusinessException extends RuntimeException{

    @Serial
    private static final long serialVersionUID = 1L;

    private String message;

    public BusinessException(String message) {
        this.message = message;
    }

    public static BusinessException businessException(String message) {
        return new  BusinessException(message);
    }
}
