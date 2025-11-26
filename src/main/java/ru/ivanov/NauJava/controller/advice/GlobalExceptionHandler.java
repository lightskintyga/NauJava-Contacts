package ru.ivanov.NauJava.controller.advice;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.bind.annotation.*;
import ru.ivanov.NauJava.dto.ErrorResponse;
import ru.ivanov.NauJava.exception.ResourceNotFoundException;

import java.util.NoSuchElementException;

@Hidden
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ErrorResponse handleGeneric(Exception e) {
        return new ErrorResponse("INTERNAL_ERROR", e.getMessage());
    }

    @ExceptionHandler({NoSuchElementException.class, EmptyResultDataAccessException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleNotFound(RuntimeException e) {
        return new ErrorResponse("NOT_FOUND", "Resource not found: " + e.getMessage());
    }

    @ExceptionHandler(HttpMessageNotWritableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorResponse handleJsonError(HttpMessageNotWritableException e) {
        return new ErrorResponse("JSON_SERIALIZATION_ERROR", "JSON serialization failed: " + e.getMessage());
    }
}