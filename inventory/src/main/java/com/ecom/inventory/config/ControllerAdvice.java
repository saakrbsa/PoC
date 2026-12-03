package com.ecom.inventory.config;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class ControllerAdvice
{
    @ExceptionHandler(exception = ConstraintViolationException.class)
    public ProblemDetail handleConstraintViolationException(ConstraintViolationException ex)
    {
        String error = ex.getConstraintViolations().stream().map(v -> v.getMessageTemplate()).collect(Collectors.joining(", "));

        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, error);
    }

    @ExceptionHandler(exception = HttpRequestMethodNotSupportedException.class)
    public ProblemDetail handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException ex)
    {
        return ProblemDetail.forStatusAndDetail(HttpStatus.METHOD_NOT_ALLOWED, ex.getMessage());
    }

    @ExceptionHandler(exception = RuntimeException.class)
    public ProblemDetail handleRuntimeException(RuntimeException ex)
    {
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
    }
}
