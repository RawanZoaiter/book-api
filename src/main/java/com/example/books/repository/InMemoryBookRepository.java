package com.example.books.repository;

import com.example.books.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/** Stores books in an in-memory List (no database). */
@Repository
public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public synchronized List<Book> findAll() {
        return List.copyOf(books);
    }

    @Override
    public synchronized Book save(Book book) {
        Book saved = book.withId(nextId.getAndIncrement());
        books.add(saved);
        return saved;
    }

    @Override
    public synchronized boolean deleteById(Long id) {
        return books.removeIf(b -> b.id().equals(id));
    }
}
