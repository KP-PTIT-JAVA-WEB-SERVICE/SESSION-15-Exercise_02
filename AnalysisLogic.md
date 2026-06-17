# Vận dụng cơ bản 2: Bảo mật API - Tùy chỉnh SecurityFilterChain cho REST API và CSRF

## Phần 1 - Phân tích logic

### Sự khác biệt giữa CSRF trong Web truyền thống và REST API

#### Web truyền thống (Session-Based)

Ứng dụng web truyền thống thường:

- sử dụng Session
- sử dụng Cookie để xác thực
- trình duyệt tự động gửi Cookie trong mọi request

Kẻ tấn công có thể lợi dụng việc trình duyệt tự động gửi Cookie để thực hiện các request giả mạo.

CSRF Token được tạo ra để ngăn chặn các request giả mạo này.

---

#### REST API (Stateless / Token-Based)

REST API hiện đại thường:

- không sử dụng Session
- không phụ thuộc Cookie
- sử dụng JWT hoặc Access Token trong Header

Ví dụ:

```http
Authorization: Bearer eyJhbGciOi...
```

Trình duyệt không tự động thêm Authorization Header.

Do đó nguy cơ CSRF giảm đáng kể.

Vì vậy nhiều REST API lựa chọn vô hiệu hóa CSRF.

---

### Tại sao không nên vô hiệu hóa CSRF một cách mù quáng?

Nếu ứng dụng web truyền thống vẫn sử dụng:

- Session
- Cookie

mà tắt CSRF hoàn toàn thì kẻ tấn công có thể lợi dụng Cookie của người dùng để gửi các request trái phép.

Ví dụ:

- Chuyển tiền
- Đổi mật khẩu
- Xóa dữ liệu

mà người dùng không hề biết.

Do đó:

- Web truyền thống nên bật CSRF.
- REST API dùng JWT/Token có thể vô hiệu hóa CSRF hoặc cấu hình CSRF phù hợp với token-based authentication.