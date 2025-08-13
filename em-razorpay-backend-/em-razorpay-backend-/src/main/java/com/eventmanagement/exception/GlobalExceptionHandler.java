package com.eventmanagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.eventmanagement.dto.CommonApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<CommonApiResponse> handleUserNotFoundException(UserNotFoundException ex) {
        CommonApiResponse apiResponse = new CommonApiResponse();
        apiResponse.setResponseMessage(ex.getMessage());
        apiResponse.setSuccess(false);
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserSaveFailedException.class)
    public ResponseEntity<CommonApiResponse> handleUserRegistrationFailedException(UserSaveFailedException ex) {
        CommonApiResponse apiResponse = new CommonApiResponse();
        apiResponse.setResponseMessage(ex.getMessage());
        apiResponse.setSuccess(false);
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CategorySaveFailedException.class)
    public ResponseEntity<CommonApiResponse> handleCategorySaveFailedException(CategorySaveFailedException ex) {
        CommonApiResponse apiResponse = new CommonApiResponse();
        apiResponse.setResponseMessage(ex.getMessage());
        apiResponse.setSuccess(false);
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EventSaveFailedException.class)
    public ResponseEntity<CommonApiResponse> handleEventSaveFailedException(EventSaveFailedException ex) {
        CommonApiResponse apiResponse = new CommonApiResponse();
        apiResponse.setResponseMessage(ex.getMessage());
        apiResponse.setSuccess(false);
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BookingSaveFailException.class)
    public ResponseEntity<CommonApiResponse> handleBookingSaveFailException(BookingSaveFailException ex) {
        CommonApiResponse apiResponse = new CommonApiResponse();
        apiResponse.setResponseMessage(ex.getMessage());
        apiResponse.setSuccess(false);
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }
}
