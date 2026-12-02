
# Y3 - THIẾT KẾ KIỂM THỬ ĐƠN VỊ VỚI AI

## 1. Mục tiêu

Sử dụng JUnit 5 để kiểm thử các chức năng xử lý nghiệp vụ trong dự án FOODGO, tập trung vào:
- Mã hóa và xác thực mật khẩu.
- Kiểm tra thông tin đặt hàng.
- Kiểm tra dữ liệu đầu vào hợp lệ và không hợp lệ.

## 2. Quá trình sử dụng AI

AI được sử dụng để hỗ trợ:
- Đề xuất các trường hợp kiểm thử cho chức năng mã hóa mật khẩu.
- Xác định các trường hợp biên của số điện thoại.
- Xây dựng kiểm thử tham số bằng @ParameterizedTest và @CsvSource.
- Kiểm thử ngoại lệ bằng assertThrows().
- Hỗ trợ tổ chức mã nguồn kiểm thử theo JUnit 5.

Các đoạn mã do AI đề xuất đã được điều chỉnh để phù hợp với cấu trúc dự án FOODGO.

## 3. Phạm vi kiểm thử

### 3.1. PasswordUtilTest

Kiểm thử các trường hợp:
- Xác thực mật khẩu đúng.
- Từ chối mật khẩu sai.
- Kiểm tra nhiều trường hợp mật khẩu khác nhau.
- Kiểm tra chuỗi mật khẩu sau khi mã hóa.
- Đảm bảo hai lần mã hóa cùng mật khẩu tạo ra kết quả khác nhau.
- Xử lý dữ liệu hash không hợp lệ.

### 3.2. CheckoutValidatorTest

Kiểm thử các trường hợp:
- Chấp nhận số điện thoại hợp lệ.
- Từ chối số điện thoại ngắn hơn quy định.
- Từ chối số điện thoại chứa ký tự không hợp lệ.
- Từ chối tên khách hàng trống.
- Từ chối địa chỉ trống.
- Từ chối giỏ hàng trống.
- Chấp nhận thông tin đặt hàng hợp lệ.

## 4. Kỹ thuật kiểm thử sử dụng

| Kỹ thuật | Mục đích |
|---|---|
| Unit Testing | Kiểm thử từng chức năng riêng biệt |
| Parameterized Testing | Kiểm thử nhiều dữ liệu đầu vào |
| Boundary Value Analysis | Kiểm tra độ dài số điện thoại từ 9 đến 15 ký tự |
| Exception Testing | Kiểm tra ngoại lệ bằng assertThrows() |
| Assertion Testing | Sử dụng assertTrue(), assertFalse(), assertEquals() và assertDoesNotThrow() |

## 5. Kết quả thực thi kiểm thử

Lệnh thực thi:

```bash
mvn clean test
```

Kết quả ngày 25/11/2026:

- Tổng số test: 21
- Thành công: 20
- Thất bại: 0
- Lỗi: 0
- Bị bỏ qua: 1
- Trạng thái: BUILD SUCCESS

Test bị bỏ qua thuộc lớp LoginTest.

## 6. Kết luận

Các bài kiểm thử đã được thực thi thành công, không có trường hợp thất bại hoặc phát sinh lỗi.

Các bài kiểm thử hiện tại tập trung vào chức năng xác thực mật khẩu và kiểm tra thông tin đặt hàng. Cần bổ sung kiểm thử tích hợp để đánh giá đầy đủ luồng xử lý HTTP Request và Response của Servlet.
