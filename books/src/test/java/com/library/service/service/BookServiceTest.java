package com.library.service.service;

import com.library.books.model.BookModel;
import com.library.books.repository.BookRepository;
import com.library.books.service.BookService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceTests {

    private BookService service;
    private BookRepository repository;

    @BeforeEach
    void setup() {
        repository = new BookRepository();
        service = new BookService(repository);
    }

    @Test
    void testAddBookSuccess() {
        BookModel book = new BookModel(null, "Java 101", "Pranjali", BigDecimal.valueOf(500), "1234567890");
        BookModel saved = service.addBook(book);

        assertNotNull(saved.getId(), "Book ID should be generated");
        assertEquals("Java 101", saved.getTitle());
    }

    @Test
    void testAddBookNegativePriceThrows() {
        BookModel book = new BookModel(null, "Java 101", "Pranjali", BigDecimal.valueOf(-10), "1234567890");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.addBook(book);
        });
        assertEquals("Price must be non-negative", exception.getMessage());
    }

    @Test
    void testGetBookByIdNotFound() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            service.getBookById(999L);
        });
        assertEquals("Book not found", exception.getMessage());
    }

    @Test
    void testGetAllBooks() {
        service.addBook(new BookModel(null, "Book1", "Author1", BigDecimal.valueOf(100), "111"));
        service.addBook(new BookModel(null, "Book2", "Author2", BigDecimal.valueOf(200), "222"));

        List<BookModel> books = service.getAllBooks();
        assertEquals(2, books.size());
    }
}
