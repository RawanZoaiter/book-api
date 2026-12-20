package com.example.books.repository;

import com.example.books.model.Book;

import java.util.List;

/** Data layer contract. */
public interface BookRepository {
    List<Book> findAll();

    Book save(Book book);

    /** @return true if a book was removed, false if the id did not exist. */
    boolean deleteById(Long id);
}
