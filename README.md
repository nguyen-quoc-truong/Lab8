# Lab 8 — Ứng dụng Quản lý Sản phẩm & Giỏ hàng (Firebase)

Ứng dụng Android quản lý danh sách truyện tranh và giỏ hàng, sử dụng **Firebase Realtime Database**.

## Chức năng
- Lấy dữ liệu sản phẩm từ Firebase Realtime Database và hiển thị trên **ListView**.
- Mỗi sản phẩm gồm: hình ảnh, tên, mô tả ngắn, giá, số lượng.
- Tải ảnh từ URL bằng **Glide**.
- Thêm sản phẩm vào **giỏ hàng**, xem giỏ, xóa sản phẩm, đặt hàng.
- Nút khởi tạo/cập nhật dữ liệu mẫu lên Firebase.

## Công nghệ
- Java, Android SDK (minSdk 24, compileSdk 35)
- Firebase Realtime Database
- Glide (load ảnh)

## Cấu trúc chính
| File | Vai trò |
|------|---------|
| `Product.java` | Model sản phẩm |
| `ProductAdapter.java` | Adapter hiển thị danh sách |
| `MainActivity.java` | Tải dữ liệu Firebase, hiển thị ListView |
| `CartManager.java` | Quản lý giỏ hàng (Singleton) |
| `CartActivity.java` / `CartAdapter.java` | Màn hình giỏ hàng |
| `DatabaseSeeder.java` | Nạp dữ liệu mẫu lên Firebase |

## Cách chạy
1. Mở project bằng Android Studio, **Sync Gradle**.
2. Chạy app trên máy ảo/thiết bị thật (cần Internet).
3. Bấm **"Cập nhật dữ liệu truyện tranh lên Firebase"** để nạp dữ liệu mẫu.

---
Nguyễn Quốc Trường
