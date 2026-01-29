# QLMyPham — Backend Demo (Tiếng Việt)

Một dự án backend demo cho hệ thống e-commerce nhỏ, viết bằng Spring Boot.

## Tổng quan
- Package chính: `QLMyPham.demo`
- Tính năng: quản lý người dùng, sản phẩm, danh mục, đơn hàng, và các endpoint dành cho admin.
- Thư mục upload avatar: `uploads/avatars` (tạo tự động khi có upload).

## Thành phần chính
- Controller: `src/main/java/QLMyPham/demo/controller`
  - `AuthController`, `UserController`, `ProductController`, `CategoryController`, `OrderController`, ...
  - Các endpoint quản trị nằm trong `controller/admin`.
- Service / Repository: chuẩn Spring Service + JPA Repository.
- Cấu hình bảo mật/JWT: `config`.

## Các endpoint nổi bật
- POST `/api/auth/login` — đăng nhập
- POST `/api/auth/register` — đăng ký (nếu có)
- PUT `/api/users/{id}` — cập nhật profile + upload avatar (multipart/form-data)
- GET `/api/users/{id}/stats` — lấy thông tin thống kê người dùng
- GET `/api/products` — danh sách sản phẩm
- GET `/api/categories` — danh mục
- POST `/api/orders` — tạo đơn hàng
- Các route admin: `/api/admin/*`

Xem chi tiết trong mã nguồn thư mục `src/main/java/QLMyPham/demo/controller`.

## Cấu hình & môi trường
- Cấu hình main: `src/main/resources/application.properties`.
- Cần JDK 11+ (hoặc phiên bản tương thích với project).
- Sử dụng Maven Wrapper (`mvnw` / `mvnw.cmd`) đi kèm.

## Chạy ứng dụng
Trên Windows (khuyến nghị):

```powershell
mvnw.cmd spring-boot:run
```

Trên macOS / Linux:

```bash
./mvnw spring-boot:run
```

Hoặc build jar:

```bash
./mvnw clean package
java -jar target/*.jar
```

## Lưu trữ avatar (upload)
- Endpoint cập nhật profile dùng `Content-Type: multipart/form-data`.
- Ví dụ curl (thay `ID` và `TOKEN` phù hợp):

```bash
curl -X PUT "http://localhost:8080/api/users/ID" \
  -H "Authorization: Bearer TOKEN" \
  -F "username=HoTen" \
  -F "email=you@example.com" \
  -F "avatar=@path/to/avatar.jpg"
```

Sau khi upload, file được lưu vào thư mục `uploads/avatars` và đường dẫn lưu trong DB là `/uploads/avatars/<filename>`.

## Ghi chú
- Thêm cấu hình CORS hoặc thay đổi cấu hình bảo mật nếu cần để truy cập từ frontend.
- Đây là dự án minh họa — chỉnh sửa, tùy chỉnh và thêm license nếu dùng cho mục đích khác.

---
Tạo để hỗ trợ phát triển local và minh họa API backend.
