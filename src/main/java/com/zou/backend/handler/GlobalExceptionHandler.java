package com.zou.backend.handler;

import com.zou.backend.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Zou
 * 全局异常捕获
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 捕获所有未明确处理的异常
    @ExceptionHandler(Exception.class)
    public Result<String> handleAllExceptions(Exception ex) {
        // 记录错误日志
        log.error("全局异常捕获: ", ex);
        return Result.fail("服务器内部错误: " + ex.getMessage());
    }

    /*
     其他更多特定的异常处理
     @ExceptionHandler(NotFoundException.class)
     public Result<String> handleNotFound(NotFoundException ex) {
         return Result.fail(ex.getMessage());
     }*/
}