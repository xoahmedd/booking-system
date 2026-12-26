package com.xopoirier.booking_system.shared.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CustomException {
    private String message;
    private HttpStatus status;
    private LocalDateTime time;
}
