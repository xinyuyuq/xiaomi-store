package com.mashang.practice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String handlerRuntimeException(RuntimeException e) {
        log.error("业务异常：{}", e.getMessage(), e);
        return e.getMessage();
    }

    @ExceptionHandler(Exception.class)
    public String handlerException(Exception e) {
        log.error("系统异常", e);
        return "服务器发生异常";
    }
}
