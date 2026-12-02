package com.poly.sof309.controllers;

import com.foodgo.controller.AdminFilter;
import com.foodgo.controller.AdminLogoutServlet;
import com.foodgo.controller.AdminServlet;
import com.foodgo.util.ProductValidator;
import com.poly.sof309.controllers.ServletTestHelper.ChainHolder;
import com.poly.sof309.controllers.ServletTestHelper.RequestHolder;
import com.poly.sof309.controllers.ServletTestHelper.ResponseHolder;
import com.poly.sof309.controllers.ServletTestHelper.SessionHolder;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * [Y3 - Tuần 2] Unit Test cho AdminServlet, AdminFilter, AdminLogoutServlet và ProductValidator.
 */
@Timeout(value = 2, unit = TimeUnit.SECONDS)
class AdminControllerTest {

    @ParameterizedTest
    @DisplayName("Kiểm tra validation sản phẩm theo giá trị biên (tên, giá >= 0, tồn kho >= 0)")
    @CsvSource({
            "'', 45000, 10, false",
            "'   ', 45000, 10, false",
            "'Burger Bo', -1000, 10, false",
            "'Burger Bo', 0, 0, true",
            "'Burger Bo', 45000, -1, false",
            "'Burger Bo', 45000, 50, true"
    })
    void testProductValidationBoundaries(String name, String priceStr, int stock, boolean expectedValid) {
        BigDecimal price = new BigDecimal(priceStr);
        if (expectedValid) {
            assertDoesNotThrow(() -> ProductValidator.validate(name, price, stock));
        } else {
            assertThrows(IllegalArgumentException.class, () -> ProductValidator.validate(name, price, stock));
        }
    }

    @ParameterizedTest
    @DisplayName("Kiểm tra validation trạng thái đơn hàng")
    @CsvSource({
            "PENDING, true",
            "CONFIRMED, true",
            "DELIVERING, true",
            "COMPLETED, true",
            "CANCELLED, true",
            "UNKNOWN, false",
            "'', false"
    })
    void testOrderStatusValidation(String status, boolean expectedValid) {
        if (expectedValid) {
            assertDoesNotThrow(() -> ProductValidator.validateOrderStatus(status));
        } else {
            assertThrows(IllegalArgumentException.class, () -> ProductValidator.validateOrderStatus(status));
        }
    }

    @Test
    @DisplayName("AdminServlet ném ServletException khi ẩn sản phẩm thiếu ID hoặc ID không hợp lệ")
    void testAdminDeleteMissingOrInvalidIdThrowsException() {
        AdminServlet servlet = new AdminServlet();
        SessionHolder session = new SessionHolder();
        RequestHolder req = new RequestHolder(session);
        req.method = "POST";
        req.params.put("action", "delete");
        req.params.put("id", "invalid_id");
        ResponseHolder resp = new ResponseHolder();

        assertThrows(ServletException.class, () -> servlet.service(req.proxy, resp.proxy));
    }

    @Test
    @DisplayName("AdminServlet ném ServletException khi lưu sản phẩm có giá âm")
    void testAdminSaveNegativePriceThrowsException() {
        AdminServlet servlet = new AdminServlet();
        SessionHolder session = new SessionHolder();
        RequestHolder req = new RequestHolder(session);
        req.method = "POST";
        req.params.put("action", "save");
        req.params.put("id", "0");
        req.params.put("categoryId", "1");
        req.params.put("name", "Pizza Test");
        req.params.put("price", "-5000");
        req.params.put("stock", "10");
        ResponseHolder resp = new ResponseHolder();

        assertThrows(ServletException.class, () -> servlet.service(req.proxy, resp.proxy));
    }

    @Test
    @DisplayName("AdminFilter chặn truy cập /admin khi chưa đăng nhập và chuyển hướng về /admin/login")
    void testAdminFilterBlocksUnauthenticatedRequest() throws Exception {
        AdminFilter filter = new AdminFilter();
        SessionHolder session = new SessionHolder();
        RequestHolder req = new RequestHolder(session);
        req.requestUri = "/FOODGO/admin";
        ResponseHolder resp = new ResponseHolder();
        ChainHolder chain = new ChainHolder();

        filter.doFilter(req.proxy, resp.proxy, chain.proxy);

        assertFalse(chain.called);
        assertEquals("/FOODGO/admin/login", resp.redirectLocation);
    }

    @Test
    @DisplayName("AdminFilter cho phép truy cập /admin khi session đã có adminId")
    void testAdminFilterAllowsAuthenticatedAdmin() throws Exception {
        AdminFilter filter = new AdminFilter();
        SessionHolder session = new SessionHolder();
        session.attributes.put("adminId", 1);
        RequestHolder req = new RequestHolder(session);
        req.requestUri = "/FOODGO/admin";
        ResponseHolder resp = new ResponseHolder();
        ChainHolder chain = new ChainHolder();

        filter.doFilter(req.proxy, resp.proxy, chain.proxy);

        assertTrue(chain.called);
        assertNull(resp.redirectLocation);
    }

    @Test
    @DisplayName("AdminLogoutServlet hủy session và chuyển hướng về trang chủ")
    void testAdminLogoutInvalidatesSession() throws Exception {
        AdminLogoutServlet servlet = new AdminLogoutServlet();
        SessionHolder session = new SessionHolder();
        session.attributes.put("adminId", 1);
        RequestHolder req = new RequestHolder(session);
        req.method = "GET";
        ResponseHolder resp = new ResponseHolder();

        servlet.service(req.proxy, resp.proxy);

        assertTrue(session.invalidated);
        assertEquals("/FOODGO/", resp.redirectLocation);
    }
}
