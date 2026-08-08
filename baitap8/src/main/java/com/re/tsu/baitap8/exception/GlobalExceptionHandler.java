package com.re.tsu.baitap8.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.re.tsu.baitap8.exception.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.rmi.StubNotFoundException;

public class GlobalExceptionHandler {
    @ExceptionHandler(StubNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStubNotFoundException(StubNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value() , ex.getMessage());
        return new ResponseEntity<>(error , HttpStatus.NOT_FOUND);
    }
}
