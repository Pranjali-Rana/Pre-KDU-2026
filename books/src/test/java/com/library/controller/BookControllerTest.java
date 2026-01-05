
// import org.springframework.web.bind.annotation.RestController;
// import com.library.books.model.BookModel;
// import com.library.books.service.BookService;
// import com.library.books.controller.BookController;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.MockitoAnnotations;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;

// import java.math.BigDecimal;
// import java.util.Arrays;
// import java.util.List;

// import static org.junit.jupiter.api.Assertions.*;
// import static org.mockito.Mockito.*;    
// @RestController
// public class BookControllerTest {

//     @Mock
//     private BookService bookService;

//     @InjectMocks
//     private BookController bookController;

//     private BookModel sampleBook;

//     @BeforeEach
//     void setUp() {
//         MockitoAnnotations.openMocks(this);
//         sampleBook = new BookModel(1L, "Test Book", "Author", new BigDecimal("500"), "ISBN123");
//     }

//     @Test
//     void testAddBook() {
//         when(bookService.addBook(sampleBook)).thenReturn(sampleBook);

//         ResponseEntity<BookModel> response = bookController.addBook(sampleBook);

//         assertEquals(HttpStatus.CREATED, response.getStatusCode());
//         assertEquals(sampleBook, response.getBody());
//         verify(bookService, times(1)).addBook(sampleBook);
//     }

//     @Test
//     void testGetBook_Success() {
//         when(bookService.getBookById(1L)).thenReturn(sampleBook);

//         ResponseEntity<BookModel> response = bookController.getBook(1L);

//         assertEquals(HttpStatus.OK, response.getStatusCode());
//         assertEquals(sampleBook, response.getBody());
//         verify(bookService, times(1)).getBookById(1L);
//     }

//     @Test
//     void testGetBook_NotFound() {
//         when(bookService.getBookById(2L)).thenThrow(new RuntimeException("Book not found"));

//         ResponseEntity<BookModel> response = bookController.getBook(2L);

//         assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
//         assertNull(response.getBody());
//         verify(bookService, times(1)).getBookById(2L);
//     }

//     @Test
//     void testGetAllBooks() {
//         List<BookModel> books = Arrays.asList(sampleBook);
//         when(bookService.getAllBooks()).thenReturn(books);

//         ResponseEntity<List<BookModel>> response = bookController.getAllBooks();

//         assertEquals(HttpStatus.OK, response.getStatusCode());
//         assertEquals(books, response.getBody());
//         verify(bookService, times(1)).getAllBooks();
//     }

//     @Test
//     void testDeleteBook_Success() {
//         doNothing().when(bookService).deleteBookById(1L);

//         ResponseEntity<Void> response = bookController.deleteBook(1L);

//         assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
//         verify(bookService, times(1)).deleteBookById(1L);
//     }

//     @Test
//     void testDeleteBook_NotFound() {
//         doThrow(new RuntimeException("Book not found")).when(bookService).deleteBookById(2L);

//         ResponseEntity<Void> response = bookController.deleteBook(2L);

//         assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
//         verify(bookService, times(1)).deleteBookById(2L);
//     }
// }
