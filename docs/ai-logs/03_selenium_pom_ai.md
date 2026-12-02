# Nhật ký AI: Selenium Page Object Model & TestNG Framework (Tuần 3 & Tuần 4 - Y4)

## 1. Ngữ cảnh & Mục tiêu
- **Dự án:** FOODGO (`http://localhost:8080/FOODGO`).
- **Mục tiêu Tuần 3 (POM):** Thiết kế các lớp Page Object trong `src/test/java/com/poly/sof309/ui/pages/` khớp đúng với DOM của các trang JSP thực tế (`admin-login.jsp`, `home.jsp`, `cart.jsp`, `checkout.jsp`, `success.jsp`, `admin.jsp`, `orders.jsp`), sử dụng `WebDriverWait`, không dùng `Thread.sleep()`.
- **Mục tiêu Tuần 4 (TestNG - kế thừa Lab 5, 6, 8):** Nâng cấp test UI sang TestNG với `@Test(groups = "smoke" / "regression")`, `dependsOnMethods`, `@DataProvider`, `ITestListener` tự động chụp ảnh vào `screenshots/` khi fail, và file cấu hình `testng.xml`.

## 2. Câu lệnh đã gửi cho AI (Prompt)
> "Hãy đọc các file JSP trong `src/main/webapp/WEB-INF/views/` của FOODGO để thiết kế các lớp Selenium Page Object (`BasePage`, `LoginPage`, `HomePage`, `CartPage`, `CheckoutPage`, `AdminPage`, `OrderHistoryPage`) dùng `WebDriverWait`. Sau đó nâng cấp bộ test UI sang TestNG (`LoginTest` dùng `@DataProvider`, `HomeAndCartTest`, `AdminCrudTest` dùng `groups` và `dependsOnMethods`), cấu hình `DriverManager` + `TestListener` (`ITestListener` lưu ảnh lỗi vào `screenshots/`) và file `testng.xml`."

## 3. Kết quả do AI sinh ra (Raw Output)
- AI sinh đầy đủ 7 lớp Page Object trong `ui/pages/`, các lớp tiện ích `DriverManager` và `TestListener` trong `ui/utils/`, cùng các lớp TestNG trong `ui/tests/` và `testng.xml`.
- Đề xuất cấu hình profile `ui-tests` trong `pom.xml` để chạy `testng.xml` qua `mvn test -Pui-tests` mà không xung đột với bộ Unit Test JUnit 5 khi chạy `mvn test`.

## 4. Chỉnh sửa của Sinh viên & Lý do sửa
- **Sửa Locator sai ở file mẫu `LoginPage.java`:** File template ban đầu dùng `By.id("username")`, `By.id("password")`, `By.id("error-message")`, nhưng `admin-login.jsp` thực tế của FOODGO chỉ có `name="username"`, `name="password"`, `form button`, và `<p class="error">`. Đã sửa toàn bộ locator theo DOM thực tế và bổ sung `WebDriverWait`.
- **Sửa URL & tài khoản mặc định trong `LoginTest.java`:** Template cũ trỏ tới `/login` với tài khoản `"admin"/"123"`, trong khi FOODGO dùng `/admin/login` và tài khoản mẫu trong `FOODGO_DB.sql` là `admin` / `Admin@123`.
- **Xử lý hộp thoại `confirm()` trên `admin.jsp`:** Khi bấm "Ẩn sản phẩm" hoặc "Khôi phục", trang Admin gọi `onsubmit="return confirm(...)"`, nên đã bổ sung `acceptAlertIfPresent()` bằng `ExpectedConditions.alertIsPresent()` trong `BasePage`/`AdminPage`.
- **Cách chạy kiểm thử UI thực tế (khi đã start Tomcat với context `/FOODGO`):**
  ```bash
  mvn test -Pui-tests
  # Hoặc chạy chế độ headless:
  mvn test -Pui-tests -Dheadless=true
  ```
