package com.pm.skyhelper.exception;

import com.pm.skyhelper.Dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MotorNotFoundException.class)
    public ResponseEntity<Object> handleMotorNotFoundException(MotorNotFoundException e) {
        Map<String, String> body = new HashMap<>();
        body.put("Motor Not Found", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Motor Not Found",body));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Object> handleUserNotFoundException(UserNotFoundException e) {
        Map<String, String> body = new HashMap<>();
        body.put("User Not Found", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("User Not Found",body));
    }

    @ExceptionHandler(InvaildOtpRequestException.class)
    public ResponseEntity<Object> handleInvaildOtpRequestException(InvaildOtpRequestException e) {
        Map<String, String> body = new HashMap<>();
        body.put("OTP Invalid", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("OTP Invalid",body));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGenericException(Exception e) {
        Map<String, String> body = new HashMap<>();
        body.put("message", e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse("Unexpected Error",body));
    }

    @ExceptionHandler(AlreadyProcessedErrorException.class)
    public ResponseEntity<Object> handleAlreadyProcessedErrorException(AlreadyProcessedErrorException e) {
        Map<String, String> body = new HashMap<>();
        body.put("Error", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(),body));
    }

    @ExceptionHandler(UnauthorizdActionException.class)
    public ResponseEntity<Object> handleUnauthorizdActionException(UnauthorizdActionException e) {
        Map<String, String> body = new HashMap<>();
        body.put("Error", e.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ApiResponse(e.getMessage(),body));
    }
}
