package J2EE_CT2.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{maSach}")
    public ResponseEntity<Book> getBookByMaSach(@PathVariable String maSach) {
        Optional<Book> book = bookService.getBookByMaSach(maSach);
        if (book.isPresent()) {
            return ResponseEntity.ok(book.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        try {
            Book savedBook = bookService.addBook(book);
            return ResponseEntity.ok(savedBook);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{maSach}")
    public ResponseEntity<Book> updateBook(@PathVariable String maSach, @RequestBody Book bookDetails) {
        Book updatedBook = bookService.updateBook(maSach, bookDetails);
        if (updatedBook != null) {
            return ResponseEntity.ok(updatedBook);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{maSach}")
    public ResponseEntity<Void> deleteBook(@PathVariable String maSach) {
        Optional<Book> book = bookService.getBookByMaSach(maSach);
        if (book.isPresent()) {
            bookService.deleteBook(maSach);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}