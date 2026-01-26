# Ứng dụng Quản lý Sách Spring Boot

Ứng dụng REST API để quản lý danh sách sách sử dụng Spring Boot.

## Cấu trúc Dự án

- **Book**: Entity đại diện cho cuốn sách với các trường: tenSach, maSach, tacGia
- **BookService**: Service chứa logic nghiệp vụ với ArrayList
- **BookController**: REST Controller cung cấp các API endpoints

## API Endpoints

### 1. Lấy tất cả sách
- **GET** `/books`
- Trả về danh sách tất cả sách

### 2. Lấy sách theo mã sách
- **GET** `/books/{maSach}`
- Tham số: `maSach` (String) - Mã sách
- Trả về sách nếu tìm thấy, 404 nếu không

### 3. Thêm sách mới
- **POST** `/books`
- Body: JSON object với tenSach, maSach, tacGia
- Trả về sách đã được tạo, 400 nếu mã sách đã tồn tại

### 4. Cập nhật sách
- **PUT** `/books/{maSach}`
- Tham số: `maSach` (String) - Mã sách cần cập nhật
- Body: JSON object với thông tin cập nhật
- Trả về sách đã cập nhật, 404 nếu không tìm thấy

### 5. Xóa sách
- **DELETE** `/books/{maSach}`
- Tham số: `maSach` (String) - Mã sách cần xóa
- Trả về 204 No Content nếu xóa thành công, 404 nếu không tìm thấy

## Ví dụ sử dụng

### Thêm sách mới
```bash
curl -X POST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{"tenSach":"Sách A", "maSach":"SA001", "tacGia":"Tác giả A"}'
```

### Lấy tất cả sách
```bash
curl http://localhost:8080/books
```

### Lấy sách theo mã sách
```bash
curl http://localhost:8080/books/MATH001
```

### Cập nhật sách
```bash
curl -X PUT http://localhost:8080/books/MATH001 \
  -H "Content-Type: application/json" \
  -d '{"tenSach":"Sách Toán Học Updated", "maSach":"MATH001", "tacGia":"Nguyễn Văn A"}'
```

### Xóa sách
```bash
curl -X DELETE http://localhost:8080/books/MATH001
```

## Chạy ứng dụng

1. Đảm bảo có Java 21 và Maven
2. Chạy lệnh: `./mvnw spring-boot:run`
3. Ứng dụng sẽ chạy trên http://localhost:8080

## Lưu trữ dữ liệu

Ứng dụng sử dụng ArrayList trong bộ nhớ để lưu trữ dữ liệu sách. Dữ liệu sẽ bị mất khi ứng dụng restart.
