
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>FOODGO ADMIN</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<header class="top">
    <b class="brand">FOODGO ADMIN</b>

    <nav>
        <a href="${pageContext.request.contextPath}/">Xem website</a>
        <a href="${pageContext.request.contextPath}/admin/logout">Đăng xuất</a>
    </nav>
</header>

<main class="container">

    <h1>Quản lý sản phẩm</h1>

    <!-- Form thêm sản phẩm -->
    <div class="panel">
        <h3>Thêm sản phẩm</h3>

        <form method="post"
              action="${pageContext.request.contextPath}/admin">

            <input type="hidden" name="action" value="save">
            <input type="hidden" name="id" value="0">
            <input type="hidden" name="tab" value="${status}">

            <div class="row">

                <select name="categoryId" required>
                    <c:forEach items="${categories}" var="c">
                        <option value="${c.id}">
                            <c:out value="${c.name}"/>
                        </option>
                    </c:forEach>
                </select>

                <input name="name"
                       placeholder="Tên món"
                       required>

                <input name="price"
                       type="number"
                       min="0"
                       step="1000"
                       placeholder="Giá"
                       required>

                <input name="stock"
                       type="number"
                       min="0"
                       placeholder="Tồn kho"
                       required>
            </div>

            <div class="row">

                <input name="imageUrl"
                       placeholder="URL hình ảnh"
                       style="flex:1">

                <input name="description"
                       placeholder="Mô tả"
                       style="flex:1">

                <button type="submit">Lưu sản phẩm</button>
            </div>
        </form>
    </div>

    <!-- Hai tab sản phẩm -->
    <div class="panel">

        <h3>Danh sách sản phẩm</h3>

        <div class="row">

            <a href="${pageContext.request.contextPath}/admin?status=active">
                <button type="button"
                    <c:if test="${status == 'active'}">
                        style="background:#2563eb;color:white"
                    </c:if>>
                    Đang kinh doanh
                </button>
            </a>

            <a href="${pageContext.request.contextPath}/admin?status=hidden">
                <button type="button"
                    <c:if test="${status == 'hidden'}">
                        style="background:#2563eb;color:white"
                    </c:if>>
                    Đã ẩn
                </button>
            </a>

        </div>

        <table>
            <tr>
                <th>ID</th>
                <th>Tên sản phẩm</th>
                <th>Giá</th>
                <th>Tồn kho</th>
                <th>Thao tác</th>
            </tr>

            <c:forEach items="${products}" var="p">
                <tr>
                    <td>${p.id}</td>

                    <td>
                        <c:out value="${p.name}"/>
                    </td>

                    <td>${p.price}</td>

                    <td>${p.stock}</td>

                    <td>
                        <c:choose>

                            <c:when test="${status == 'active'}">

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin"
                                      onsubmit="return confirm('Ban co chac muon an san pham nay?')">

                                    <input type="hidden"
                                           name="action"
                                           value="delete">

                                    <input type="hidden"
                                           name="id"
                                           value="${p.id}">

                                    <input type="hidden"
                                           name="tab"
                                           value="active">

                                    <button type="submit" class="danger">
                                        Ẩn sản phẩm
                                    </button>
                                </form>

                            </c:when>

                            <c:otherwise>

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin"
                                      onsubmit="return confirm('Ban co chac muon khoi phuc san pham nay?')">

                                    <input type="hidden"
                                           name="action"
                                           value="restore">

                                    <input type="hidden"
                                           name="id"
                                           value="${p.id}">

                                    <input type="hidden"
                                           name="tab"
                                           value="hidden">

                                    <button type="submit">
                                        Khôi phục
                                    </button>
                                </form>

                            </c:otherwise>

                        </c:choose>
                    </td>
                </tr>
            </c:forEach>

            <c:if test="${empty products}">
                <tr>
                    <td colspan="5">
                        Không có sản phẩm trong danh sách này.
                    </td>
                </tr>
            </c:if>

        </table>
    </div>

    <!-- Quản lý đơn hàng -->
    <h2>Đơn hàng gần đây</h2>

    <table>
        <tr>
            <th>Mã</th>
            <th>Khách</th>
            <th>SĐT</th>
            <th>Tổng</th>
            <th>Trạng thái</th>
            <th>Cập nhật</th>
        </tr>

        <c:forEach items="${orders}" var="o">
            <tr>
                <td>#${o.id}</td>

                <td>
                    <c:out value="${o.name}"/>
                </td>

                <td>${o.phone}</td>
                <td>${o.total}</td>
                <td>${o.status}</td>

                <td>
                    <form method="post"
                          action="${pageContext.request.contextPath}/admin">

                        <input type="hidden"
                               name="action"
                               value="status">

                        <input type="hidden"
                               name="id"
                               value="${o.id}">

                        <input type="hidden"
                               name="tab"
                               value="${status}">

                        <select name="status">
                            <option value="PENDING">PENDING</option>
                            <option value="CONFIRMED">CONFIRMED</option>
                            <option value="DELIVERING">DELIVERING</option>
                            <option value="COMPLETED">COMPLETED</option>
                            <option value="CANCELLED">CANCELLED</option>
                        </select>

                        <button type="submit">Cập nhật</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

</main>

</body>
</html>
