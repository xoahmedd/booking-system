package com.xopoirier.booking_system.shared.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionsHandler {
    
    @ExceptionHandler (NotFoundException.class)
    public ResponseEntity<CustomException> notFound(NotFoundException ex){
        CustomException exx = new CustomException(
            ex.getMessage(),
            HttpStatus.NOT_FOUND,
            LocalDateTime.now()
        );
        return new ResponseEntity<>(exx, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<CustomException> badRequest(BadRequestException ex) {
        CustomException exx = new CustomException(
            ex.getMessage(),
            HttpStatus.BAD_REQUEST,
            LocalDateTime.now()
        );
        return new ResponseEntity<>(exx, HttpStatus.BAD_REQUEST);
    }
}
