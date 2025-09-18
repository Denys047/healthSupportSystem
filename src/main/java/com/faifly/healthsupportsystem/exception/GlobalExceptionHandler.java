package com.faifly.healthsupportsystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

import static com.faifly.healthsupportsystem.common.Constants.*;
import static java.util.stream.Collectors.*;
import static org.springframework.http.HttpStatus.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleNotFoundException(ResourceNotFoundException ex) {
        return ResponseEntity
                .of(buildSimpleProblemDetail(NOT_FOUND, ex.getMessage()))
                .build();
    }

    @ExceptionHandler(VisitConflictException.class)
    public ResponseEntity<ProblemDetail> handleVisitConflictException(VisitConflictException ex) {
        return ResponseEntity
                .of(buildSimpleProblemDetail(CONFLICT, ex.getMessage()))
                .build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        ProblemDetail pd = buildSimpleProblemDetail(BAD_REQUEST, VALIDATION_FAIL);
        pd.setProperty("errors", extraError(ex));
        return ResponseEntity.of(pd).build();
    }

    private ProblemDetail buildSimpleProblemDetail(HttpStatus status, String message) {
        return ProblemDetail.forStatusAndDetail(status, message);
    }

    private Map<String, Object> extraError(MethodArgumentNotValidException ex) {
        return ex.getBindingResult()
                .getFieldErrors()
                .stream().collect(toMap(FieldError::getField, FieldError::getDefaultMessage));
    }

}
