package com.example.HostelManagementApp.Exception.GlobalHandler;


import com.example.HostelManagementApp.Exception.ApiError;
import com.example.HostelManagementApp.Exception.CustomExc.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.Time;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleInValidArgs(MethodArgumentNotValidException ex) {
        String errorMsg = ex.getBindingResult() // Returns the object that contains all the errors
                .getFieldErrors() // Returns list of Field Error
                .stream() // Make them streams so we can map them
                .map(
                        error -> error.getField()+" : "+error.getDefaultMessage()
                )// Gives a list of error messages
                .findFirst() // We will take first message
                .orElse("Not Valid Arguments");
        return new ResponseEntity<>(
                new ApiError("Validation Error",
                        errorMsg),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BlockNotFoundException.class)
    public ResponseEntity<ApiError> handleBlockNotFoundException(BlockNotFoundException ex) {
        return new ResponseEntity<>(
                new ApiError("Block Not Found Exception",
                        ex.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }
    @ExceptionHandler(BlockFilledException.class)
    public ResponseEntity<ApiError> handleBlockFilledException(BlockFilledException message) {
        return new ResponseEntity<>(
                new ApiError("Block Filled Exception",
                        message.getMessage()),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(WingNotFoundException.class)
    public ResponseEntity<ApiError> handleWingNotFoundException(WingNotFoundException message) {
        return new ResponseEntity<>(
                new ApiError("Wing Not Found Exception",
                        message.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(WingFilledException.class)
    public ResponseEntity<ApiError> handleWingFilledException(WingFilledException message) {
        return new ResponseEntity<>(
                new ApiError("Wing Filled Exception",
                        message.getMessage()),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(RoomFilledException.class)
    public ResponseEntity<ApiError> handleRoomFilledException(RoomFilledException message) {
        return new ResponseEntity<>(
                new ApiError("Room Filled Exception",
                        message.getMessage()),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(RoomNotFoundException.class)
    public ResponseEntity<ApiError> handleRoomNotFoundException(RoomNotFoundException message) {
        return new ResponseEntity<>(
                new ApiError("Room Not Found Exception",
                        message.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }


    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ApiError> handleStudentNotFoundException(StudentNotFoundException message) {
        return new ResponseEntity<>(
                new ApiError("Student Not Found Exception",
                        message.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(StudentAlreadyPresentException.class)
    public ResponseEntity<ApiError> handleStudentAlreadyPresentException(
            StudentAlreadyPresentException message) {
        return new ResponseEntity<>(
                new ApiError("Student is already present exception",
                        message.getMessage()),
                HttpStatus.NOT_ACCEPTABLE
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> generalExceptionHandler(Exception message) {

        return new ResponseEntity<>(
                new ApiError("Internal Error",
                        message.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );

    }


}
