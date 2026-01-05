package com.library.books.repository;

import com.library.books.model.BookModel;
import org.springframework.stereotype.Repository;

import java.util.*;
@Repository
public class BookRepository {

    private final Map<Long, BookModel> store = new HashMap<>();
    private long currentId = 1;

    public BookModel save(BookModel book) {

        // Generate ID if not present
        if (book.getId() == null) {
            book.setId(currentId++);
        }

        // Save SAME object
        store.put(book.getId(), book);

        return book;
    }
    public boolean deleteById(Long id) {
        if (store.containsKey(id)) {
            store.remove(id);
            return true;
        }
        return false; // book not found
    }

    public Optional<BookModel> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }
    public Optional<BookModel> findByAuthor(String author) {
        return store.values().stream()
                .filter(book -> book.getAuthor().equals(author))
                .findFirst();
    }
    public List<BookModel> findAll() {
        return new ArrayList<>(store.values());
    }
}
