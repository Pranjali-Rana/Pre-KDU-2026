/**com.library.books.model
 * Package containing model classes for the library books application.
 * 
 * This package defines the data models and entity classes used throughout
 * the books management system, including representations of books, authors,
 * and other library-related entities.
 */
package com.library.books.model;

import java.math.BigDecimal;

public class BookModel {
    private Long id;
    private String title;
    private String author;
    private BigDecimal price;
    private String isbn;

    public BookModel() {}

    public BookModel(Long id, String title, String author, BigDecimal price, String isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}
