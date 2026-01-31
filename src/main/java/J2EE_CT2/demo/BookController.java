package J2EE_CT2.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/")
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("book", new Book());
        return "books";
    }

    @PostMapping("/")
    public String addBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        try {
            bookService.addBook(book);
            redirectAttributes.addFlashAttribute("successMessage", "Thêm sách thành công!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Mã sách đã tồn tại!");
        }
        return "redirect:/";
    }

    @GetMapping("/{maSach}/edit")
    public String editBookForm(@PathVariable String maSach, Model model, RedirectAttributes redirectAttributes) {
        var book = bookService.getBookByMaSach(maSach);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            model.addAttribute("books", bookService.getAllBooks());
            model.addAttribute("editing", true);
            return "books";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy sách!");
            return "redirect:/";
        }
    }

    @PostMapping("/{maSach}")
    public String updateBook(@PathVariable String maSach, @ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        Book updatedBook = bookService.updateBook(maSach, book);
        if (updatedBook != null) {
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật sách thành công!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể cập nhật sách!");
        }
        return "redirect:/";
    }

    @PostMapping("/{maSach}/delete")
    public String deleteBook(@PathVariable String maSach, RedirectAttributes redirectAttributes) {
        var book = bookService.getBookByMaSach(maSach);
        if (book.isPresent()) {
            bookService.deleteBook(maSach);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa sách thành công!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy sách!");
        }
        return "redirect:/";
    }
}