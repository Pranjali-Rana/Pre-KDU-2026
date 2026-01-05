package com.library.books.service;

import com.library.books.model.BookModel;
import com.library.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public BookModel addBook(BookModel book) {
        if (book.getPrice() == null || book.getPrice().signum() < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        return repository.save(book);
    }

    public BookModel getBookById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }
    public BookModel getBookByAuthor(String author) {
        return repository.findByAuthor(author)
                .orElseThrow(() -> new RuntimeException("No Books by this author"));
    }
    public List<BookModel> getAllBooks() {
        return repository.findAll();
    }
    public void deleteBookById(Long id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new RuntimeException("Book not found with id: " + id);
        }
    }

}
