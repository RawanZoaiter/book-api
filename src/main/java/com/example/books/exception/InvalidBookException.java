package com.example.books.exception;

/** Thrown when a book fails validation (maps to HTTP 400). */
public class InvalidBookException extends RuntimeException {
    public InvalidBookException(String message) {
        super(message);
    }
}
