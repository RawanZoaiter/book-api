package com.example.books.service;

import com.example.books.exception.BookNotFoundException;
import com.example.books.exception.InvalidBookException;
import com.example.books.model.Book;
import com.example.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Business rules and validation. Talks only to the repository layer. */
@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repository;

    public BookServiceImpl(BookRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    @Override
    public Book addBook(Book book) {
        if (book == null || isBlank(book.title())) {
            throw new InvalidBookException("Book title must not be empty");
        }
        if (isBlank(book.author())) {
            throw new InvalidBookException("Book author must not be empty");
        }
        return repository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        if (!repository.deleteById(id)) {
            throw new BookNotFoundException("Book with id " + id + " not found");
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
