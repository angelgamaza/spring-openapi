package com.gamaza.examples.springopenapi.config;

import com.gamaza.examples.springopenapi.exception.NotFoundException;
import com.gamaza.examples.springopenapi.generated.dto.ErrorDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = NotFoundException.class)
    ResponseEntity<ErrorDto> handleNotFoundException(Exception exception) {
        return new ResponseEntity<>(
                new ErrorDto(NOT_FOUND.value(), exception.getMessage()),
                NOT_FOUND
        );
    }

}
