    package com.techmasters.student.Mgntsys.exceptions;

    // Runtime exception to be thrown when a token is invalid or expired
    public class InvalidTokenException extends RuntimeException {
        public InvalidTokenException(String message) {
            super(message);
        }
    }