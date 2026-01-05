package com.library.books.controller;

import com.library.books.model.BookModel;
import com.library.books.service.BookService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final BookService service;

    public AuthorController(BookService service) {
        this.service = service;
    }


    @GetMapping("/{author}")
    public ResponseEntity<BookModel> getBook(@PathVariable String author) {
        try {
            return ResponseEntity.ok(service.getBookByAuthor(author));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    
    // Optional
    @GetMapping
    public ResponseEntity<List<BookModel>> getAllBooks() {
        return ResponseEntity.ok(service.getAllBooks());
    }
}