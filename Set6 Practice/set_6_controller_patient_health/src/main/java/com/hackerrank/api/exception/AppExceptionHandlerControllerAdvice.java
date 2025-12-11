package com.hackerrank.api.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class AppExceptionHandlerControllerAdvice extends ResponseEntityExceptionHandler {

    @ExceptionHandler(value = {ElementNotFoundException.class, BadRequestException.class, MethodArgumentTypeMismatchException.class})
    protected ResponseEntity<Object> handleBug(RuntimeException ex, WebRequest request) {
    	HttpStatus status=null;
//        return handleExceptionInternal(ex, ex.getMessage(), new HttpHeaders(),
//        	    (ex instanceof ElementNotFoundException) ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST, request);
        
        
        if(ex instanceof ElementNotFoundException) {
        	status = HttpStatus.NOT_FOUND;
        }
        else if(ex instanceof BadRequestException) {
        	status = HttpStatus.BAD_REQUEST;
        }
        
        return handleExceptionInternal(ex, ex.getMessage(), new HttpHeaders(),status, request);
    }
    
    
}