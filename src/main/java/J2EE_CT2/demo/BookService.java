package J2EE_CT2.demo;

import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();

    @PostConstruct
    public void init() {
        // Thêm 3 cuốn sách mẫu
        books.add(new Book("Sách Toán Học", "MATH001", "Nguyễn Văn A"));
        books.add(new Book("Sách Văn Học", "LIT001", "Trần Thị B"));
        books.add(new Book("Sách Khoa Học", "SCI001", "Lê Văn C"));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public Optional<Book> getBookByMaSach(String maSach) {
        return books.stream().filter(book -> book.getMaSach().equals(maSach)).findFirst();
    }

    public Book addBook(Book book) {
        // Kiểm tra mã sách đã tồn tại chưa
        if (getBookByMaSach(book.getMaSach()).isPresent()) {
            throw new IllegalArgumentException("Mã sách đã tồn tại: " + book.getMaSach());
        }
        books.add(book);
        return book;
    }

    public Book updateBook(String maSach, Book bookDetails) {
        Optional<Book> optionalBook = getBookByMaSach(maSach);
        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setTenSach(bookDetails.getTenSach());
            book.setMaSach(bookDetails.getMaSach());
            book.setTacGia(bookDetails.getTacGia());
            return book;
        }
        return null;
    }

    public void deleteBook(String maSach) {
        books.removeIf(book -> book.getMaSach().equals(maSach));
    }
}