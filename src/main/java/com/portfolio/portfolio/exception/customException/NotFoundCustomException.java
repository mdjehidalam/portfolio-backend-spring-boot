package com.portfolio.portfolio.exception.customException;

import com.portfolio.portfolio.advices.Code;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class NotFoundCustomException extends RuntimeException {
    private Code code;

    public NotFoundCustomException(String message, Code code) {
        super(message);
        this.code = code;
    }
}
