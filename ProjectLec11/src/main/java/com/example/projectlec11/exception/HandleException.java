package com.example.projectlec11.exception;

import com.example.projectlec11.services.impl.BundleMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@ControllerAdvice
public class HandleException {

    private BundleMessageService bundleMessageService;
    @Autowired
    public HandleException(BundleMessageService bundleMessageService) {
        this.bundleMessageService = bundleMessageService;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageResponse> handleException(Exception exception){
      return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body( bundleMessageService.getMessages(exception.getMessage()));

    }

    //IT IS THE SAME FUNCTION BUT IT HANDLES DIFFERENT TYPE OF EXCEPTION
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<MessageResponse> handleIllegalArgumentException(IllegalArgumentException exception){
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body( bundleMessageService.getMessages(exception.getMessage()));

    }

    //at this exception it may return more than error message exception
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<MessageResponse>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors(); //for each field error message we handle it
        List<MessageResponse> messageRespons = fieldErrors.stream().map(fieldError ->  bundleMessageService.getMessages(fieldError.getDefaultMessage())).toList();
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(messageRespons);

    }



}
