package com.example.nativespringdatajpamapstructquerydsl.controller;

import com.example.nativespringdatajpamapstructquerydsl.exception.TestException;
import com.example.nativespringdatajpamapstructquerydsl.model.dto.BadRequestResponse;
import com.example.nativespringdatajpamapstructquerydsl.model.dto.TestErrorResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@ControllerAdvice
public class TestControllerAdvice {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = {TestException.class})
    public @ResponseBody TestErrorResponse handleTestException(TestException e) {
        log.error("[ERROR] - {}", e.getMessage(), e);
        return new TestErrorResponse(e.getMessage());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(value = {EntityNotFoundException.class})
    public @ResponseBody TestErrorResponse handleEntityNotFoundException(EntityNotFoundException e) {
        log.error("[ERROR] - {}", e.getMessage(), e);
        return new TestErrorResponse(e.getMessage());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = {ConstraintViolationException.class})
    public @ResponseBody BadRequestResponse handleConstraintViolationException(ConstraintViolationException e) {
        BadRequestResponse badRequestResponse = new BadRequestResponse();
        Map<String, List<String>> errors = new HashMap<>();

        for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
            String path = violation.getPropertyPath().toString();
            int dotLastIndex = path.lastIndexOf('.');
            String field =  path.substring(dotLastIndex + 1);

            String message = violation.getMessage();

            List<String> errorMessages = errors.get(path);
            if (errorMessages == null) {
                errorMessages = new ArrayList<>();

                errors.put(field, errorMessages);
            }

            errorMessages.add(message);
        }

        badRequestResponse.setErrors(errors);
        return badRequestResponse;
    }
}
