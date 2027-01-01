package com.xopoirier.booking_system.shared.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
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

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<CustomException> accessDenied(AccessDeniedException ex) {
        CustomException exx = new CustomException(
            ex.getMessage(),
            HttpStatus.FORBIDDEN,
            LocalDateTime.now()
        );

        return new ResponseEntity<>(exx, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<CustomException> authenticationFailed(
            AuthenticationException ex
    ) {
        CustomException exception = new CustomException(
            "Invalid email or password",
            HttpStatus.UNAUTHORIZED,
            LocalDateTime.now()
        );

        return new ResponseEntity<>(exception, HttpStatus.UNAUTHORIZED);
    }
}
