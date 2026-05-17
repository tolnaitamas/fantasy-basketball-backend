package io.github.tolnaitamas.fantasybasketball.exception;

import jakarta.persistence.NoResultException;
import jakarta.servlet.ServletException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Centralized exception handling component for the entire application.
 * This class uses {@link RestControllerAdvice} to intercept exceptions thrown by
 * controller methods and transform them into standardized, client-friendly
 * JSON error responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles generic {@link RuntimeException} instances thrown during request processing.
     * This method captures the exception message and wraps it in a JSON object
     * before returning it with a 400 Bad Request status code.
     *
     * @param ex the runtime exception encountered
     * @return a {@link ResponseEntity} containing a map with the error message and a 400 status
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Handles {@link NoResultException} thrown typically by JPA/Hibernate when a query
     * expects to return a single result but finds none.
     *
     * @param ex the NoResultException encountered
     * @return a {@link ResponseEntity} containing a map with a specific error message and a 404 Not Found status
     */
    @ExceptionHandler(NoResultException.class)
    public ResponseEntity<Map<String, String>> handleNoResultException(NoResultException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    /**
     * Handles {@link NumberFormatException} thrown when the application attempts to convert
     * a string (e.g., from a path variable or request parameter) into a numeric type but fails.
     *
     * @param ex the NumberFormatException encountered
     * @return a {@link ResponseEntity} containing a map with the error message and a 400 Bad Request status
     */
    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<Map<String, String>> handleNumberFormatException(NumberFormatException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Handles {@link IOException} thrown during input/output operations, such as network
     * streaming or file processing failures.
     *
     * @param ex the IOException encountered
     * @return a {@link ResponseEntity} containing a map with the error message and a 500 Internal Server Error status
     */
    @ExceptionHandler(IOException.class)
    public ResponseEntity<Map<String, String>> handleIOException(IOException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    /**
     * Handles {@link ServletException} thrown by the underlying servlet container.
     *
     * @param ex the ServletException encountered
     * @return a {@link ResponseEntity} containing a map with the error message and a 500 Internal Server Error status
     */
    @ExceptionHandler(ServletException.class)
    public ResponseEntity<Map<String, String>> handleServletException(ServletException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    /**
     * Fallback handler for all other unhandled {@link Exception}s.
     * Acts as a global safety net to ensure no raw Java stack traces are leaked to the client.
     *
     * @param ex the general Exception encountered
     * @return a {@link ResponseEntity} containing a map with a generic error message and a 500 Internal Server Error status
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneralException(Exception ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}