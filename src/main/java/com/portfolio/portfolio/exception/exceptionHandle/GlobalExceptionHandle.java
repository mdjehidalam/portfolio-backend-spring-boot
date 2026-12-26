package com.portfolio.portfolio.exception.exceptionHandle;

import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;

import com.portfolio.portfolio.exception.customException.AlreadyFoundException;
import com.portfolio.portfolio.exception.customException.CustomException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandle {
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ApiResponse<Void>> handleCustomException(
            CustomException ex) {

        Code code = ex.getCode();

        return ResponseEntity
                .status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        ex.getMessage(),
                        null
                ));
    }


    @ExceptionHandler(AlreadyFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleAlreadyFound(
            AlreadyFoundException ex) {

        Code code = ex.getCode();

        return ResponseEntity
                .status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        ex.getMessage(),
                        null
                ));
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ApiResponse<Void>> handleAlreadyFound(NullPointerException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ApiResponse.<Void>builder()
                        .message(ex.getMessage())
                        .build()
        );
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> handleException(RuntimeException ex) {
        Code code = Code.INTERNAL_SERVER_ERROR;
        return ResponseEntity
                .status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        code.getMessage(),
                        null
                ));
    }

}
