# Phần mềm Quản lý Sinh viên (Java Swing + SQL Server)

## Chức năng
- Form 1: Quản lý sinh viên: thêm, sửa, xóa, hiển thị.
- Form 2: Quản lý lớp: thêm, sửa, xóa, hiển thị.
- Form 3: Tìm kiếm sinh viên theo mã, tên hoặc lớp.
- Kết nối SQL Server bằng JDBC.

## Cài đặt cơ sở dữ liệu
1. Mở SQL Server Management Studio (SSMS).
2. Mở file `database.sql`, chạy toàn bộ script.
3. Mở `src/DBConnection.java` và sửa USER/PASSWORD cho đúng SQL Server của bạn.

## Cài JDBC
Tải Microsoft JDBC Driver for SQL Server từ trang Microsoft. Thêm file `mssql-jdbc-*.jar` vào Libraries/Classpath của IDE.

## Chạy
- Mở thư mục dự án trong NetBeans hoặc IntelliJ.
- Thêm JDBC driver vào project.
- Chạy `src/Main.java`.

## Đẩy code lên GitHub
1. Tạo repository mới trên GitHub, ví dụ `QuanLySinhVienJava`.
2. Upload toàn bộ file trong thư mục dự án (hoặc dùng Git).
3. Đặt repository ở chế độ Public để giảng viên có thể xem.
4. Copy URL repository và dán vào mục nộp bài trên LMS.
