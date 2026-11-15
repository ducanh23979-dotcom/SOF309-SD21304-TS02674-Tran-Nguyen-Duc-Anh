# TEST CASES – FOODGO

## Hướng dẫn thực thi
- Thực thi trên `http://localhost:8080/FOODGO/` sau khi deploy thành công.
- Trước mỗi test, ghi lại dữ liệu thực tế và ID sản phẩm/đơn hàng.
- Trạng thái ban đầu của tất cả test case: **Not Run**.
- Với test database, thay `<orderId>` bằng mã đơn thực tế.
- Các test `TC-ADMIN-010` đến `TC-ADMIN-012` chỉ áp dụng nếu phần mở rộng khôi phục sản phẩm đã được tích hợp vào bản đang chạy.

## Test cases

### TC-ENV-001 – Mở trang chủ
- **Module:** Deploy
- **Priority:** High
- **Preconditions:** Tomcat chạy; WAR FOODGO deploy thành công
- **Test steps:** Truy cập http://localhost:8080/FOODGO/
- **Expected result:** Trang chủ FOODGO hiển thị; không có HTTP 404/500.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ENV-002 – Kết nối SQL Server
- **Module:** Database
- **Priority:** Critical
- **Preconditions:** SQL Server chạy; db.properties hợp lệ
- **Test steps:** Mở trang chủ và tải danh sách sản phẩm; kiểm tra log
- **Expected result:** Ứng dụng truy vấn FOODGO_DB thành công; không có lỗi JDBC.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-HOME-001 – Hiển thị sản phẩm
- **Module:** Trang chủ
- **Priority:** High
- **Preconditions:** Database có sản phẩm IsActive=1
- **Test steps:** Mở trang chủ
- **Expected result:** Danh sách sản phẩm đang hoạt động hiển thị tên, giá, mô tả, tồn kho.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-HOME-002 – Tìm từ khóa tồn tại
- **Module:** Tìm kiếm
- **Priority:** Medium
- **Preconditions:** Có sản phẩm tên/mô tả chứa 'burger'
- **Test steps:** Nhập burger vào ô tìm kiếm và submit
- **Expected result:** Chỉ các sản phẩm khớp từ khóa được hiển thị.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-HOME-003 – Tìm từ khóa không tồn tại
- **Module:** Tìm kiếm
- **Priority:** Low
- **Preconditions:** Website truy cập được
- **Test steps:** Tìm chuỗi không có trong tên/mô tả
- **Expected result:** Hiển thị thông báo không tìm thấy; trang không lỗi.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-HOME-004 – Lọc theo danh mục hợp lệ
- **Module:** Lọc danh mục
- **Priority:** Medium
- **Preconditions:** Có category và sản phẩm đang hoạt động thuộc danh mục
- **Test steps:** Chọn một danh mục và bấm Tìm kiếm
- **Expected result:** Chỉ hiển thị sản phẩm đang hoạt động thuộc danh mục đã chọn.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-HOME-005 – Không chọn danh mục
- **Module:** Lọc danh mục
- **Priority:** Low
- **Preconditions:** Website truy cập được
- **Test steps:** Chọn Tất cả danh mục và tìm kiếm
- **Expected result:** Hiển thị tất cả sản phẩm đang hoạt động.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CART-001 – Thêm sản phẩm vào giỏ
- **Module:** Giỏ hàng
- **Priority:** High
- **Preconditions:** Có sản phẩm IsActive=1
- **Test steps:** Bấm Thêm vào giỏ; mở Giỏ hàng
- **Expected result:** Sản phẩm xuất hiện với số lượng 1.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CART-002 – Thêm cùng sản phẩm lần hai
- **Module:** Giỏ hàng
- **Priority:** Medium
- **Preconditions:** Sản phẩm đã có trong giỏ
- **Test steps:** Bấm Thêm vào giỏ lần nữa
- **Expected result:** Số lượng tăng thêm 1; không tạo dòng trùng.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CART-003 – Cập nhật số lượng hợp lệ
- **Module:** Giỏ hàng
- **Priority:** High
- **Preconditions:** Giỏ có ít nhất một sản phẩm
- **Test steps:** Đổi qty của sản phẩm thành 3; bấm Cập nhật giỏ
- **Expected result:** Số lượng hiển thị là 3 và tổng tạm tính được cập nhật.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CART-004 – Cập nhật số lượng bằng 0
- **Module:** Giỏ hàng
- **Priority:** Medium
- **Preconditions:** Giỏ có sản phẩm
- **Test steps:** Đặt số lượng bằng 0 và cập nhật
- **Expected result:** Sản phẩm bị loại khỏi giỏ.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CART-005 – Xóa một sản phẩm
- **Module:** Giỏ hàng
- **Priority:** Medium
- **Preconditions:** Giỏ có từ hai sản phẩm trở lên
- **Test steps:** Bấm Xóa tại một sản phẩm
- **Expected result:** Chỉ sản phẩm được chọn bị xóa.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CART-006 – Xóa toàn bộ giỏ
- **Module:** Giỏ hàng
- **Priority:** Medium
- **Preconditions:** Giỏ có ít nhất một sản phẩm
- **Test steps:** Bấm Xóa giỏ
- **Expected result:** Giỏ trống và hiển thị thông báo giỏ hàng đang trống.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CART-007 – Giới hạn số lượng tối đa
- **Module:** Giỏ hàng
- **Priority:** Low
- **Preconditions:** Giỏ có sản phẩm
- **Test steps:** Thử cập nhật số lượng lớn hơn 99
- **Expected result:** Số lượng được giới hạn tối đa 99 theo xử lý CartServlet.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CHECK-001 – Truy cập checkout khi giỏ trống
- **Module:** Checkout
- **Priority:** High
- **Preconditions:** Giỏ hàng trống
- **Test steps:** Truy cập /checkout
- **Expected result:** Ứng dụng chuyển về /cart; không tạo đơn.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CHECK-002 – Đặt hàng hợp lệ
- **Module:** Checkout
- **Priority:** Critical
- **Preconditions:** Giỏ có sản phẩm; DB hoạt động
- **Test steps:** Nhập tên, số điện thoại hợp lệ, địa chỉ; xác nhận đặt hàng
- **Expected result:** Hiển thị trang thành công và mã đơn hàng.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CHECK-003 – Thiếu họ tên
- **Module:** Checkout
- **Priority:** High
- **Preconditions:** Giỏ có sản phẩm
- **Test steps:** Để trống name và submit POST
- **Expected result:** Không tạo đơn; hiển thị lỗi validation.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CHECK-004 – Thiếu số điện thoại
- **Module:** Checkout
- **Priority:** High
- **Preconditions:** Giỏ có sản phẩm
- **Test steps:** Để trống phone và submit
- **Expected result:** Không tạo đơn; hiển thị lỗi validation.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CHECK-005 – Số điện thoại sai định dạng
- **Module:** Checkout
- **Priority:** High
- **Preconditions:** Giỏ có sản phẩm
- **Test steps:** Nhập chuỗi chữ hoặc số điện thoại ngắn hơn 9 ký tự
- **Expected result:** Không tạo đơn; validation từ chối dữ liệu.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CHECK-006 – Thiếu địa chỉ
- **Module:** Checkout
- **Priority:** High
- **Preconditions:** Giỏ có sản phẩm
- **Test steps:** Để trống address và submit
- **Expected result:** Không tạo đơn; hiển thị lỗi validation.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-CHECK-007 – Ghi chú tùy chọn
- **Module:** Checkout
- **Priority:** Low
- **Preconditions:** Giỏ có sản phẩm; thông tin bắt buộc hợp lệ
- **Test steps:** Để trống note và đặt hàng
- **Expected result:** Đơn được tạo; Note được lưu NULL/rỗng phù hợp.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-DB-001 – Đối chiếu Orders sau checkout
- **Module:** Database
- **Priority:** Critical
- **Preconditions:** Đã đặt hàng thành công; biết orderId
- **Test steps:** Chạy SELECT * FROM Orders WHERE OrderID=<orderId>
- **Expected result:** Có đúng một bản ghi đơn; CustomerName, Phone, Address, TotalAmount đúng; Status=PENDING.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-DB-002 – Đối chiếu OrderDetails
- **Module:** Database
- **Priority:** Critical
- **Preconditions:** Đã đặt đơn có nhiều sản phẩm
- **Test steps:** SELECT * FROM OrderDetails WHERE OrderID=<orderId>
- **Expected result:** Mỗi sản phẩm trong giỏ có chi tiết tương ứng; Quantity và UnitPrice đúng.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-DB-003 – Tính toàn vẹn khóa ngoại
- **Module:** Database
- **Priority:** High
- **Preconditions:** Có OrderDetails
- **Test steps:** Kiểm tra ProductID và OrderID trong OrderDetails
- **Expected result:** Các khóa tham chiếu tới Products và Orders tồn tại.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ORDER-001 – Tra cứu bằng số điện thoại đúng
- **Module:** Tra cứu đơn
- **Priority:** High
- **Preconditions:** Đã tạo đơn bằng số điện thoại thử
- **Test steps:** Mở /orders?phone=0901234567
- **Expected result:** Danh sách đơn tương ứng hiển thị mã, ngày, tổng tiền, trạng thái.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ORDER-002 – Tra cứu số điện thoại không có đơn
- **Module:** Tra cứu đơn
- **Priority:** Low
- **Preconditions:** Có thể truy cập trang tra cứu
- **Test steps:** Nhập số điện thoại chưa từng đặt
- **Expected result:** Hiển thị Không tìm thấy đơn hàng.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-001 – Đăng nhập đúng tài khoản
- **Module:** Admin
- **Priority:** Critical
- **Preconditions:** Tài khoản admin mẫu còn tồn tại
- **Test steps:** Mở /admin/login; nhập admin / Admin@123
- **Expected result:** Đăng nhập thành công và chuyển tới /admin.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-002 – Đăng nhập sai mật khẩu
- **Module:** Admin
- **Priority:** High
- **Preconditions:** Đang ở trang đăng nhập
- **Test steps:** Nhập admin và mật khẩu sai
- **Expected result:** Không đăng nhập; hiển thị thông báo tài khoản/mật khẩu không đúng.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-003 – Truy cập /admin khi chưa đăng nhập
- **Module:** Phân quyền
- **Priority:** Critical
- **Preconditions:** Xóa session hoặc dùng cửa sổ riêng
- **Test steps:** Truy cập /admin trực tiếp
- **Expected result:** AdminFilter chuyển hướng tới /admin/login.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-004 – Đăng xuất
- **Module:** Admin
- **Priority:** Medium
- **Preconditions:** Đã đăng nhập admin
- **Test steps:** Bấm Đăng xuất; sau đó truy cập /admin
- **Expected result:** Session bị hủy; truy cập /admin bị chuyển về trang login.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-005 – Thêm sản phẩm hợp lệ
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Admin đã đăng nhập; có Category đang hoạt động
- **Test steps:** Nhập danh mục, tên, giá >=0, tồn kho >=0; lưu
- **Expected result:** Sản phẩm mới được lưu; xuất hiện trong danh sách đang hoạt động.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-006 – Thêm sản phẩm thiếu tên
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Admin đã đăng nhập
- **Test steps:** Gửi form với name rỗng
- **Expected result:** Validation HTML/server-side ngăn lưu; không tạo sản phẩm.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-007 – Giá âm
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Admin đã đăng nhập
- **Test steps:** Gửi POST với price âm (bỏ qua validation HTML nếu cần)
- **Expected result:** Không lưu; validation hoặc CHECK constraint từ chối.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-008 – Tồn kho âm
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Admin đã đăng nhập
- **Test steps:** Gửi POST với stock âm
- **Expected result:** Không lưu; validation hoặc CHECK constraint từ chối.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-009 – Ẩn sản phẩm
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Admin đã đăng nhập; có sản phẩm đang hoạt động
- **Test steps:** Bấm Ẩn tại sản phẩm; kiểm tra DB
- **Expected result:** Products.IsActive chuyển thành 0; sản phẩm không còn xuất hiện trên trang chủ.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-010 – Khôi phục sản phẩm
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Đã tích hợp phần mở rộng restore; có sản phẩm IsActive=0
- **Test steps:** Mở tab Đã ẩn; bấm Khôi phục; kiểm tra DB
- **Expected result:** Products.IsActive chuyển thành 1; sản phẩm xuất hiện lại trên trang chủ và tab Đang kinh doanh.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-011 – Khôi phục với ID rỗng
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Đã tích hợp restore
- **Test steps:** Gửi POST action=restore nhưng thiếu id hoặc id rỗng
- **Expected result:** Ứng dụng từ chối có kiểm soát; không phát sinh NumberFormatException không xử lý hoặc cập nhật nhầm bản ghi.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-012 – Hai tab lọc đúng trạng thái
- **Module:** Sản phẩm
- **Priority:** High
- **Preconditions:** Đã tích hợp findAllByStatus và giao diện hai tab
- **Test steps:** Mở status=active rồi status=hidden
- **Expected result:** Tab active chỉ có IsActive=1; tab hidden chỉ có IsActive=0.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-013 – Cập nhật trạng thái hợp lệ
- **Module:** Đơn hàng
- **Priority:** High
- **Preconditions:** Admin đăng nhập; có đơn hàng
- **Test steps:** Chọn CONFIRMED và cập nhật
- **Expected result:** Orders.Status đổi thành CONFIRMED trong DB.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-ADMIN-014 – Cập nhật trạng thái không hợp lệ
- **Module:** Đơn hàng
- **Priority:** High
- **Preconditions:** Admin đăng nhập; có đơn hàng
- **Test steps:** Gửi POST status=INVALID
- **Expected result:** DAO từ chối IllegalArgumentException; trạng thái DB không đổi.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-DB-004 – Ràng buộc giá sản phẩm
- **Module:** Database
- **Priority:** Medium
- **Preconditions:** Có quyền truy vấn DB
- **Test steps:** Thử INSERT/UPDATE Products với Price < 0
- **Expected result:** SQL Server từ chối theo CK_Products_Price.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-DB-005 – Ràng buộc tồn kho
- **Module:** Database
- **Priority:** Medium
- **Preconditions:** Có quyền truy vấn DB
- **Test steps:** Thử INSERT/UPDATE Products với Stock < 0
- **Expected result:** SQL Server từ chối theo CK_Products_Stock.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-DB-006 – Ràng buộc số lượng chi tiết đơn
- **Module:** Database
- **Priority:** Medium
- **Preconditions:** Có OrderID và ProductID hợp lệ
- **Test steps:** Thử INSERT OrderDetails với Quantity=0
- **Expected result:** SQL Server từ chối theo CK_OrderDetails_Qty.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-DB-007 – Ràng buộc trạng thái đơn
- **Module:** Database
- **Priority:** Medium
- **Preconditions:** Có đơn hàng
- **Test steps:** Thử UPDATE Orders SET Status='INVALID'
- **Expected result:** SQL Server từ chối theo CK_Orders_Status.
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

### TC-REG-001 – Giỏ hàng sau thay đổi admin
- **Module:** Regression
- **Priority:** High
- **Preconditions:** Có sản phẩm hoạt động
- **Test steps:** Thêm sản phẩm vào giỏ; thực hiện đăng nhập admin ở tab khác; quay lại giỏ
- **Expected result:** Giỏ session vẫn hiển thị đúng các mục và số lượng (trong cùng session/cookie).
- **Actual result:** Chưa thực thi
- **Status:** Not Run
- **Evidence / Defect ID:** —

## Truy vấn SQL hỗ trợ đối chiếu

```sql
USE FOODGO_DB;

-- Danh mục và sản phẩm
SELECT CategoryID, CategoryName, IsActive FROM Categories;
SELECT ProductID, ProductName, Price, Stock, IsActive
FROM Products ORDER BY ProductID;

-- Đơn hàng mới nhất
SELECT TOP 20 * FROM Orders ORDER BY CreatedAt DESC;

-- Chi tiết đơn hàng (thay mã đơn)
SELECT * FROM OrderDetails WHERE OrderID = <orderId>;

-- Kiểm tra sản phẩm ẩn/đang hoạt động
SELECT ProductID, ProductName, IsActive
FROM Products WHERE IsActive = 0 OR IsActive = 1;
```

## Lưu ý về source
- Source ZIP ban đầu có chức năng ẩn sản phẩm bằng cách cập nhật `Products.IsActive=0`, nhưng không có hàm restore hoặc lọc hai tab. Các test khôi phục là test cho phần mở rộng đã trao đổi trong quá trình sửa.
- `CartItems` có trong schema nhưng luồng giỏ hàng hiện tại dùng HTTP Session.
- README nêu rõ chưa có cổng thanh toán và chưa trừ tồn kho tự động sau checkout.
- Test case cần được thực thi thực tế; tài liệu này không khẳng định các test đã Passed.
