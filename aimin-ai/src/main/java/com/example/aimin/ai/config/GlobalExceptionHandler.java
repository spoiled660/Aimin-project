package com.example.aimin.ai.config;

import com.example.aimin.base.response.Result;
import com.example.aimin.base.response.exception.BusinessException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public Result<?> businessException(BusinessException ex) {
        String message = ex.getMessage();
        return Result.error(message);
    }
}
