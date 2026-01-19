import java.util.*;

public class BookManager {
    private List<Book> books;
    private Scanner scanner;

    public BookManager() {
        this.books = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    // 1. Thêm một cuốn sách
    public void addBook() {
        System.out.println("\n=== Thêm cuốn sách mới ===");
        System.out.print("Nhập ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        // Kiểm tra ID đã tồn tại
        if (books.stream().anyMatch(b -> b.getId() == id)) {
            System.out.println("ID này đã tồn tại!");
            return;
        }

        System.out.print("Nhập tựa đề: ");
        String title = scanner.nextLine();

        System.out.print("Nhập tác giả: ");
        String author = scanner.nextLine();

        System.out.print("Nhập giá: ");
        double price = scanner.nextDouble();

        System.out.print("Nhập số lượng: ");
        int quantity = scanner.nextInt();

        books.add(new Book(id, title, author, price, quantity));
        System.out.println("Thêm sách thành công!");
    }

    // 2. Xóa một cuốn sách
    public void deleteBook() {
        System.out.println("\n=== Xóa cuốn sách ===");
        System.out.print("Nhập ID sách cần xóa: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean removed = books.removeIf(book -> book.getId() == id);
        if (removed) {
            System.out.println("Xóa sách thành công!");
        } else {
            System.out.println("Không tìm thấy sách với ID: " + id);
        }
    }

    // 3. Thay đổi thông tin cuốn sách
    public void updateBook() {
        System.out.println("\n=== Thay đổi thông tin sách ===");
        System.out.print("Nhập ID sách cần thay đổi: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Optional<Book> bookOpt = books.stream().filter(b -> b.getId() == id).findFirst();
        if (bookOpt.isEmpty()) {
            System.out.println("Không tìm thấy sách với ID: " + id);
            return;
        }

        Book book = bookOpt.get();
        System.out.println("Thông tin hiện tại: " + book);

        System.out.print("Nhập tựa đề mới (Enter để bỏ qua): ");
        String title = scanner.nextLine();
        if (!title.isEmpty()) {
            book.setTitle(title);
        }

        System.out.print("Nhập tác giả mới (Enter để bỏ qua): ");
        String author = scanner.nextLine();
        if (!author.isEmpty()) {
            book.setAuthor(author);
        }

        System.out.print("Nhập giá mới (0 để bỏ qua): ");
        double price = scanner.nextDouble();
        if (price > 0) {
            book.setPrice(price);
        }

        System.out.print("Nhập số lượng mới (0 để bỏ qua): ");
        int quantity = scanner.nextInt();
        if (quantity > 0) {
            book.setQuantity(quantity);
        }

        System.out.println("Cập nhật sách thành công!");
    }

    // 4. Xuất thông tin tất cả các cuốn sách
    public void displayAllBooks() {
        System.out.println("\n=== Danh sách tất cả cuốn sách ===");
        if (books.isEmpty()) {
            System.out.println("Không có sách nào trong kho!");
            return;
        }
        books.forEach(System.out::println);
    }

    // 5. Tìm kiếm sách có chứa từ "lập trình" (không phân biệt hoa/thường)
    public void searchProgrammingBooks() {
        System.out.println("\n=== Tìm kiếm sách có từ 'lập trình' ===");
        List<Book> result = books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains("lập trình"))
                .toList();

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy sách nào có chứa 'lập trình' trong tựa đề!");
        } else {
            System.out.println("Kết quả tìm kiếm:");
            result.forEach(System.out::println);
        }
    }

    // 6. Tìm K cuốn sách có giá <= P
    public void findBooksByPriceAndQuantity() {
        System.out.println("\n=== Tìm kiếm sách theo giá và số lượng ===");
        System.out.print("Nhập số lượng K: ");
        int k = scanner.nextInt();

        System.out.print("Nhập giá P tối đa: ");
        double p = scanner.nextDouble();
        scanner.nextLine();

        List<Book> result = books.stream()
                .filter(b -> b.getPrice() <= p)
                .limit(k)
                .toList();

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy sách nào với tiêu chí tìm kiếm!");
        } else {
            System.out.println("Kết quả tìm kiếm (tối đa " + k + " cuốn có giá <= " + p + "):");
            result.forEach(System.out::println);
        }
    }

    // 7. Hiển thị sách của danh sách tác giả nhập vào
    public void findBooksByAuthors() {
        System.out.println("\n=== Tìm kiếm sách theo danh sách tác giả ===");
        System.out.print("Nhập số lượng tác giả: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        Set<String> authors = new HashSet<>();
        for (int i = 0; i < count; i++) {
            System.out.print("Nhập tên tác giả " + (i + 1) + ": ");
            authors.add(scanner.nextLine().trim());
        }

        List<Book> result = books.stream()
                .filter(b -> authors.contains(b.getAuthor()))
                .toList();

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy sách nào của các tác giả này!");
        } else {
            System.out.println("Danh sách sách của các tác giả đó:");
            result.forEach(System.out::println);
        }
    }

    // Menu chính
    public void showMenu() {
        while (true) {
            System.out.println("\n========== MENU QUẢN LÝ SÁCH ==========");
            System.out.println("1. Thêm cuốn sách");
            System.out.println("2. Xóa cuốn sách");
            System.out.println("3. Thay đổi thông tin sách");
            System.out.println("4. Xuất thông tin tất cả sách");
            System.out.println("5. Tìm sách có chứa từ 'lập trình'");
            System.out.println("6. Tìm K cuốn sách có giá <= P");
            System.out.println("7. Tìm sách theo danh sách tác giả");
            System.out.println("0. Thoát");
            System.out.println("========================================");
            System.out.print("Chọn chức năng: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    deleteBook();
                    break;
                case 3:
                    updateBook();
                    break;
                case 4:
                    displayAllBooks();
                    break;
                case 5:
                    searchProgrammingBooks();
                    break;
                case 6:
                    findBooksByPriceAndQuantity();
                    break;
                case 7:
                    findBooksByAuthors();
                    break;
                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void main(String[] args) {
        BookManager manager = new BookManager();
        
        // Thêm dữ liệu mẫu
        manager.books.add(new Book(1, "Java Lập Trình Cơ Bản", "Nguyễn Văn A", 150000, 5));
        manager.books.add(new Book(2, "Lập Trình Web với Spring Boot", "Trần Văn B", 200000, 3));
        manager.books.add(new Book(3, "C++ Nâng Cao", "Lê Văn C", 180000, 4));
        manager.books.add(new Book(4, "Python Lập Trình Máy Học", "Phạm Văn D", 220000, 2));
        manager.books.add(new Book(5, "JavaScript Toàn Tập", "Nguyễn Văn E", 160000, 6));
        
        manager.showMenu();
    }
}
