package com.porfolio.portfolio.Exceptions;

import com.porfolio.portfolio.Exceptions.Exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GlobalControllerExceptionHandler {

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(ProjectNotFoundException.class)
    public HttpErrorInfo handleProjectNotFound(HttpServletRequest request, Exception ex) {
        return createHttpErrorInfo(NOT_FOUND, request, ex.getMessage());
    }

    @ResponseStatus(UNAUTHORIZED)
    @ExceptionHandler(InvalidCredentialsException.class)
    public HttpErrorInfo handleInvalidCredentials(HttpServletRequest request, Exception ex) {
        return createHttpErrorInfo(UNAUTHORIZED, request, ex.getMessage());
    }

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(ContactMessageNotFoundException.class)
    public HttpErrorInfo handleContactMessageNotFound(HttpServletRequest request, Exception ex) {
        return createHttpErrorInfo(NOT_FOUND, request, ex.getMessage());
    }

    @ResponseStatus(UNPROCESSABLE_ENTITY)
    @ExceptionHandler(InvalidInputException.class)
    public HttpErrorInfo handleInvalidInput(HttpServletRequest request, Exception ex) {
        return createHttpErrorInfo(UNPROCESSABLE_ENTITY, request, ex.getMessage());
    }

    @ResponseStatus(UNPROCESSABLE_ENTITY)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public HttpErrorInfo handleValidation(HttpServletRequest request, MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + " " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return createHttpErrorInfo(UNPROCESSABLE_ENTITY, request, message);
    }

    @ResponseStatus(FORBIDDEN)
    @ExceptionHandler(NotAuthorizeException.class)
    public HttpErrorInfo handleForbidden(HttpServletRequest request, Exception ex) {
        return createHttpErrorInfo(FORBIDDEN, request, ex.getMessage());
    }

    @ResponseStatus(CONFLICT)
    @ExceptionHandler(ConflictException.class)
    public HttpErrorInfo handleConflict(HttpServletRequest request, Exception ex) {
        return createHttpErrorInfo(CONFLICT, request, ex.getMessage());
    }

    private HttpErrorInfo createHttpErrorInfo(HttpStatus status, HttpServletRequest request, String message) {
        return new HttpErrorInfo(status, request.getRequestURI(), message);
    }
}