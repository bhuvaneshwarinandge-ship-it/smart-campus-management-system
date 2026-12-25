package com.techmasters.student.Mgntsys.exceptions;

import com.techmasters.student.Mgntsys.dtos.CommonResponse;

import io.jsonwebtoken.JwtException; // Import the base JwtException

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1) Validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CommonResponse> handleValidationErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(err -> {
            String field = ((FieldError) err).getField();
            String msg = err.getDefaultMessage();
            errors.put(field, msg);
        });

        CommonResponse res = new CommonResponse(false, "Validation failed", errors);
        return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<String> handleMaxSizeException(MaxUploadSizeExceededException exc) {
        return ResponseEntity
                .status(HttpStatus.PAYLOAD_TOO_LARGE)
                .body("❌ File too large! Maximum allowed size is 50MB.");
    }

    // 2) JWT issues (Consolidated Handler)
    @ExceptionHandler({
        io.jsonwebtoken.ExpiredJwtException.class,
        io.jsonwebtoken.security.SignatureException.class,
        io.jsonwebtoken.MalformedJwtException.class,
        io.jsonwebtoken.ClaimJwtException.class, // Add ClaimJwtException explicitly if needed
        io.jsonwebtoken.JwtException.class // Catches all other generic JWT issues
    })
    public ResponseEntity<CommonResponse> handleJwtErrors(JwtException ex) { // Use JwtException as method argument
        // You can log ex.getMessage() here to see the specific error
        CommonResponse res = new CommonResponse(false, "Invalid or expired token", null);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(res);
    }


    // 3) Unauthorized
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<CommonResponse> handleUnauthorized(UnauthorizedException ex) {

        CommonResponse res = new CommonResponse(false, ex.getMessage(), null);
        return new ResponseEntity<>(res, HttpStatus.UNAUTHORIZED);
    }

    // You should also add a handler for ResourceNotFoundException
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<CommonResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        CommonResponse res = new CommonResponse(false, ex.getMessage(), null);
        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
    }


    // 5) Runtime exceptions (Place this before Fallback, after specific handlers)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<CommonResponse> handleRuntime(RuntimeException ex) {

        CommonResponse res = new CommonResponse(false, ex.getMessage(), null);
        return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
    }

    // 6) Fallback (Must be the last one, as it catches everything)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<CommonResponse> handleGeneral(Exception ex) {

        ex.printStackTrace();
        CommonResponse res = new CommonResponse(false, "Internal server error", null);
        return new ResponseEntity<>(res, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}