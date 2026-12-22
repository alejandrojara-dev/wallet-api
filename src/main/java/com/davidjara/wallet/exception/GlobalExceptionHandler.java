package com.davidjara.wallet.exception;

import com.davidjara.wallet.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiError handleNotFound(AccountNotFoundException e){
        return new ApiError(HttpStatus.NOT_FOUND.value(), e.getMessage(), null, LocalDateTime.now());
    }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        @ResponseStatus(HttpStatus.BAD_REQUEST)
        public ApiError handleValidation(MethodArgumentNotValidException e){
            Map<String, String> errors = new HashMap<>();

            for (FieldError error: e.getBindingResult().getFieldErrors()){
                errors.put(error.getField(), error.getDefaultMessage());
            }

            return new ApiError(HttpStatus.BAD_REQUEST.value(), "Validation failed", errors, LocalDateTime.now());
        }
}
    