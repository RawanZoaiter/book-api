package com.example.books.model;

/** Book entity. Immutable record; the id is assigned by the repository. */
public record Book(Long id, String title, String author, String isbn, Integer publishedYear) {

    public Book withId(Long newId) {
        return new Book(newId, title, author, isbn, publishedYear);
    }
}
