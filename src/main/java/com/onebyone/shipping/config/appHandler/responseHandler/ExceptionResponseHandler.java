package com.onebyone.shipping.config.appHandler.responseHandler;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.*;

@RestControllerAdvice
public class ExceptionResponseHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> notValid(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, List<String>> errors = new HashMap<>();
        
        ex.getBindingResult().getFieldErrors().forEach(err -> {
            List<String> errorMsg = errors.get(err.getField());
            if(errorMsg == null) {
                errorMsg = new ArrayList<String>();
            }
            errorMsg.add(err.getDefaultMessage());
            errors.put(err.getField(), errorMsg);
        });
        
        return ResponseHandler.output(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST, "Bad Request", errors);
    }
    
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<?> notValuePresent(NoSuchElementException ex, HttpServletRequest request) {
        // StackTraceElement[] stackTraceElements = ex.getStackTrace();
        return ResponseHandler.output(
            HttpStatus.UNPROCESSABLE_ENTITY.value(),
            HttpStatus.UNPROCESSABLE_ENTITY,
            ex.getMessage(), null
        );
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> throwException(Exception ex, HttpServletRequest request) {
        System.out.println(ex);
        StackTraceElement[] stackTraceElements = ex.getStackTrace();
        if(ex.getClass().equals(IllegalArgumentException.class)) {
            
            return ResponseHandler.output(
                HttpStatus.UNPROCESSABLE_ENTITY.value(),
                HttpStatus.UNPROCESSABLE_ENTITY,
                ex.getMessage(), null
            );
        }
        
        return ResponseHandler.output(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            HttpStatus.INTERNAL_SERVER_ERROR,
            ex.getClass() +"-"+ ex.getMessage() + " | " + stackTraceElements[0], null
        );
    }
}
