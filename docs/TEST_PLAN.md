# TEST PLAN – FOODGO

## 1. Thông tin chung
- **Dự án:** FOODGO – Website đặt món ăn trực tuyến
- **Môn học:** SOF309 – Kiểm thử nâng cao cùng AI
- **Repository đề xuất:** `SOF309_SD21304_TS02674_TranNguyenDucAnh`
- **Phiên bản kiểm thử:** 1.0
- **Loại kiểm thử:** Kiểm thử chức năng, kiểm thử tích hợp giao diện–Servlet–DAO–SQL Server, kiểm thử dữ liệu và kiểm thử hồi quy cơ bản.
- **Cơ sở lập kế hoạch:** Source ZIP FOODGO được cung cấp (README, JSP, Servlet, DAO, model, pom.xml và `database/FOODGO_DB.sql`). Chức năng khôi phục sản phẩm là phần mở rộng được trao đổi và bổ sung sau source gốc; cần xác nhận đã tích hợp trong bản đang chạy.

## 2. Mục tiêu
1. Xác minh website triển khai và truy cập được tại `http://localhost:8080/FOODGO/`.
2. Kiểm tra luồng xem/tìm kiếm/lọc sản phẩm, giỏ hàng, checkout và tra cứu đơn hàng.
3. Kiểm tra đăng nhập/đăng xuất quản trị, phân quyền trang admin, quản lý sản phẩm và trạng thái đơn.
4. Kiểm tra tính toàn vẹn dữ liệu trong SQL Server: Orders, OrderDetails, Products, Categories, Users.
5. Phát hiện lỗi giao diện, lỗi xử lý dữ liệu, lỗi validation và lỗi tích hợp JDBC.

## 3. Phạm vi kiểm thử

### Trong phạm vi
- Trang chủ: hiển thị sản phẩm đang hoạt động, tìm theo từ khóa, lọc danh mục.
- Giỏ hàng lưu trong HTTP Session: thêm, tăng số lượng, cập nhật, xóa món, xóa toàn bộ.
- Checkout: kiểm tra họ tên, số điện thoại, địa chỉ, giỏ không rỗng; tạo đơn và chi tiết đơn trong transaction.
- Tra cứu đơn hàng theo số điện thoại.
- Admin: đăng nhập bằng tài khoản ADMIN, chặn truy cập chưa đăng nhập, đăng xuất.
- Admin: thêm sản phẩm, ẩn sản phẩm (soft delete), cập nhật trạng thái đơn hàng.
- Khôi phục sản phẩm và hai tab Đang kinh doanh/Đã ẩn: kiểm thử theo phiên bản đã được bổ sung; không có trong ZIP gốc nên phải xác nhận source triển khai có `restore()` và lọc theo `IsActive`.
- Database: ràng buộc khóa chính/ngoại, CHECK, UNIQUE và dữ liệu sau thao tác.

### Ngoài phạm vi / giới hạn đã biết
- Thanh toán trực tuyến/payment gateway.
- Tài khoản khách hàng và xác thực OTP; tra cứu đơn hiện dựa trên số điện thoại.
- Giỏ hàng lưu database: source sử dụng Session; bảng `CartItems` tồn tại nhưng không được dùng trong luồng giỏ hàng hiện tại.
- Trừ tồn kho tự động sau checkout: README xác nhận chưa triển khai.
- Sửa sản phẩm và CRUD danh mục: README ghi nhận chưa có trong starter.
- Kiểm thử tải lớn, bảo mật chuyên sâu, triển khai production.

## 4. Cơ sở kiểm thử và kiến trúc
- **Frontend:** JSP, HTML, CSS, JSTL.
- **Backend:** Java Servlet (Jakarta Servlet 6.1), DAO, Model.
- **Database:** Microsoft SQL Server, database `FOODGO_DB`.
- **Build:** Maven WAR.
- **Runtime được README yêu cầu:** JDK 21, Apache Tomcat 11.0, Eclipse; URL context `/FOODGO/`.
- **JDBC:** Microsoft SQL Server JDBC Driver; kết nối mặc định localhost:1433 trong `db.properties`.
- **Các bảng chính:** Users, Categories, Products, Orders, OrderDetails, CartItems.

## 5. Môi trường kiểm thử
| Thành phần | Cấu hình |
|---|---|
| OS | Windows (môi trường dự kiến; ghi lại phiên bản thực tế khi chạy) |
| IDE | Eclipse |
| JDK | Java 21 |
| Build | Maven |
| Application server | Apache Tomcat 11.0.x |
| Database | Microsoft SQL Server, SSMS |
| JDBC endpoint | localhost:1433 (nếu dùng cấu hình mặc định) |
| Base URL | `http://localhost:8080/FOODGO/` |
| Browser | Chrome/Edge phiên bản đang cài |
| Database | `FOODGO_DB` |

> Các phiên bản OS, browser và SQL Server cụ thể phải được ghi lại theo máy thực tế; không được xem là đã xác minh chỉ từ source.

## 6. Dữ liệu kiểm thử
- Dữ liệu mẫu trong `database/FOODGO_DB.sql`: 5 danh mục và 8 sản phẩm.
- Admin mẫu: `admin` / `Admin@123` (chỉ dùng môi trường local; đổi mật khẩu nếu dùng lâu dài).
- Số điện thoại kiểm thử hợp lệ: `0901234567`.
- Dữ liệu đặt hàng ví dụ: tên `Nguyen Van A`, địa chỉ `12 Nguyen Trai, Quan 1`.
- Sản phẩm thử: dùng ProductID thực tế lấy từ `SELECT ProductID, ProductName, Price, Stock, IsActive FROM Products`.
- **Cảnh báo:** SQL script DROP và tạo lại các bảng; không chạy trên database có dữ liệu cần giữ.

## 7. Chiến lược và kỹ thuật kiểm thử
- Kiểm thử hộp đen theo luồng người dùng.
- Phân vùng tương đương và phân tích giá trị biên cho trường checkout, số lượng, giá, tồn kho.
- Kiểm thử trạng thái và chuyển trạng thái đơn hàng.
- Kiểm thử tích hợp giao diện → Servlet → DAO → SQL Server.
- Kiểm thử database bằng truy vấn SELECT trước/sau thao tác.
- Kiểm thử âm: dữ liệu thiếu, sai định dạng, tài khoản không hợp lệ, truy cập trái phép.
- Kiểm thử hồi quy các luồng mua hàng sau khi thay đổi code admin.

## 8. Tiêu chí bắt đầu
- Source import Maven thành công, Maven dependencies được tải.
- Tomcat 11 được cấu hình và deploy thành công.
- SQL Server đang chạy, TCP/IP và cổng được cấu hình phù hợp.
- Database `FOODGO_DB` đã được tạo bằng script và `db.properties` có thông tin kết nối hợp lệ.
- Có tài khoản admin mẫu.
- Có dữ liệu sản phẩm/danh mục để kiểm thử.

## 9. Tiêu chí kết thúc
- Tất cả test case mức Critical/High đã thực thi.
- Không còn lỗi Critical/High chưa xử lý trong các luồng chính.
- Kết quả mong đợi được đối chiếu với giao diện và database.
- Các lỗi còn tồn tại được ghi nhận kèm bước tái hiện, mức độ và bằng chứng.
- Test report ghi rõ Passed/Failed/Blocked/Not Run; không đánh dấu Passed nếu chưa chạy thực tế.

## 10. Rủi ro và biện pháp
| Rủi ro | Ảnh hưởng | Biện pháp |
|---|---|---|
| JDBC không kết nối SQL Server | Hầu hết chức năng DB bị Blocked | Kiểm tra service, TCP/IP, port, credentials, `db.properties` |
| Context path khác `/FOODGO` | URL 404 | Kiểm tra tên WAR/context trên Tomcat |
| Script SQL chạy lại làm mất dữ liệu | Mất dữ liệu kiểm thử | Backup DB; chỉ chạy trên DB test |
| Source restore không đồng bộ | Không kiểm thử được khôi phục | Xác nhận `AdminServlet`, `ProductDAO`, `admin.jsp` có xử lý restore |
| Dữ liệu mẫu thay đổi | Kết quả khác dự kiến | Chuẩn bị dữ liệu riêng và ghi ProductID/OrderID |
| Session hết hạn | Giỏ hàng/admin session mất | Đăng nhập/tạo giỏ lại trước test |

## 11. Lịch kiểm thử đề xuất
1. Chuẩn bị môi trường và dữ liệu.
2. Smoke test deploy và kết nối DB.
3. Kiểm thử trang chủ và tìm kiếm.
4. Kiểm thử giỏ hàng và checkout.
5. Kiểm thử tra cứu đơn.
6. Kiểm thử admin và thao tác database.
7. Kiểm thử hồi quy, tổng hợp kết quả và defect report.

## 12. Deliverables
- `TEST_PLAN.md` và `TEST_PLAN.docx`.
- `TEST_CASES.md` và `TEST_CASES.docx`.
- Bằng chứng kiểm thử: ảnh chụp màn hình, truy vấn SQL, log Tomcat.
- Defect log / test execution report (lập sau khi thực thi).

## 13. Quy ước trạng thái
- **Not Run:** Chưa thực thi.
- **Passed:** Kết quả thực tế khớp Expected Result.
- **Failed:** Kết quả thực tế khác Expected Result.
- **Blocked:** Không thể thực thi do môi trường/tiền điều kiện.
