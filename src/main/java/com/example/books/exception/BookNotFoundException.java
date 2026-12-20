package com.example.books.exception;

/** Thrown when a book id does not exist (maps to HTTP 404). */
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String message) {
        super(message);
    }
}
