package com.portfolio.portfolio.exception.customException;

import com.portfolio.portfolio.advices.Code;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter

public class AlreadyFoundException extends RuntimeException {
    private Code code;

    public AlreadyFoundException(String message, Code code) {
        super(message);
        this.code = code;
    }

}
