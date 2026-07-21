package com.sfl.droneservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            LowBatteryException.class)
    public ResponseEntity<com.example.droneservice.exception.ErrorResponse>
    handleLowBattery(
            LowBatteryException ex) {

        com.example.droneservice.exception.ErrorResponse error =
                new com.example.droneservice.exception.ErrorResponse(
                        LocalDateTime.now(),
                        400,
                        "BAD_REQUEST",
                        ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.BAD_REQUEST);
    }
}