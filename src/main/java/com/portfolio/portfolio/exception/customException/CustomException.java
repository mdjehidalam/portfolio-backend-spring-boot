package com.portfolio.portfolio.exception.customException;

import com.portfolio.portfolio.advices.Code;
import lombok.Getter;

@Getter
public class CustomException extends RuntimeException {

    private final Code code;

    public CustomException(String message, Code code) {
        super(message);
        this.code = code;
    }
}
