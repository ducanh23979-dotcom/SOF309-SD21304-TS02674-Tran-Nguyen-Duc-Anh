# Nhật ký AI: Thiết kế & Viết Unit Test Controller với JUnit 5 (Tuần 2 - Y3)

## 1. Ngữ cảnh & Mục tiêu
- **Dự án:** FOODGO – Website đặt món ăn trực tuyến (Jakarta Servlet 6.1, JSP, SQL Server).
- **Mục tiêu Tuần 2 (kế thừa Lab 2 & Lab 3):**
  - Viết Unit Test cho các Controller (`CheckoutServlet`, `CartServlet`, `AdminServlet`, `AdminFilter`, `AdminLogoutServlet`) trong `src/test/java/com/poly/sof309/controllers/`.
  - Áp dụng `@ParameterizedTest` + `@CsvSource` kiểm thử phân vùng biên dữ liệu form.
  - Áp dụng `assertThrows()` kiểm thử ngoại lệ nghiệp vụ và `@Timeout(value = 2, unit = TimeUnit.SECONDS)` kiểm tra thời gian xử lý.

## 2. Câu lệnh đã gửi cho AI (Prompt)
> "Dựa trên mã nguồn Servlet của dự án FOODGO (`CheckoutServlet`, `CartServlet`, `AdminServlet`, `AdminFilter`), hãy viết bộ Unit Test bằng JUnit 5 trong package `com.poly.sof309.controllers` chạy được độc lập không cần Tomcat hay SQL Server. Áp dụng `@ParameterizedTest` + `@CsvSource` cho dữ liệu biên (số điện thoại 9-15 ký tự, số lượng giỏ hàng 0..99..>99, giá và tồn kho sản phẩm), `assertThrows()` bắt lỗi nghiệp vụ và `@Timeout`."

## 3. Kết quả do AI sinh ra (Raw Output)
- AI đề xuất tách logic kiểm tra dữ liệu sản phẩm và trạng thái đơn hàng sang lớp `ProductValidator` tương tự `CheckoutValidator`.
- AI sinh các lớp `CheckoutControllerTest`, `CartControllerTest`, `AdminControllerTest` cùng lớp giả lập Servlet `ServletTestHelper` dùng `java.lang.reflect.Proxy`.

## 4. Chỉnh sửa của Sinh viên & Lý do sửa
- **Điểm cần sửa 1 (Shadowing biến trong `ServletTestHelper`):** Trong lambda `InvocationHandler` của `Proxy`, tham số `method` trùng tên với thuộc tính `RequestHolder.method`, nên đã sửa lại thành `this.method` và khởi tạo `proxy` trong constructor để tránh lỗi biên dịch `variable sessionHolder might not have been initialized`.
- **Điểm cần sửa 2 (Tránh NullPointerException ở `AdminServlet`):** Khi tham số `name` bị `null`, lệnh `req.getParameter("name").trim()` cũ bị NPE trước khi kiểm tra rỗng. Đã gọi `ProductValidator.validate(rawName, price, stock)` trước khi gọi `trim()`.
- **Kết quả chạy kiểm thử (`mvn test`):**
  - `AdminControllerTest`: 18/18 Pass
  - `CartControllerTest`: 11/11 Pass
  - `CheckoutControllerTest`: 13/13 Pass
  - `CheckoutValidatorTest`: 10/10 Pass
  - `PasswordUtilTest`: 8/8 Pass
  - `SampleControllerTest`: 2/2 Pass
  - **Tổng cộng:** 62 tests run, 0 failures, 0 errors, 0 skipped (**BUILD SUCCESS**).
