package com.poly.sof309.controllers;

import com.foodgo.controller.CartServlet;
import com.foodgo.model.CartItem;
import com.foodgo.model.Product;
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
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * [Y3 - Tuần 2] Unit Test cho CartServlet và CartItem.
 * Kiểm tra cập nhật số lượng biên (0, 1, 99, >99), xóa món, xóa giỏ và ngoại lệ.
 */
@Timeout(value = 2, unit = TimeUnit.SECONDS)
class CartControllerTest {

    private Product createProduct(int id, String name, String price) {
        Product p = new Product();
        p.setId(id);
        p.setName(name);
        p.setPrice(new BigDecimal(price));
        p.setStock(50);
        p.setActive(true);
        return p;
    }

    @ParameterizedTest
    @DisplayName("Cập nhật số lượng giỏ hàng theo giá trị biên (<=0 xóa, 1..99 giữ nguyên, >99 giới hạn 99)")
    @CsvSource({
            "-1, false, 0",
            "0, false, 0",
            "1, true, 1",
            "5, true, 5",
            "99, true, 99",
            "100, true, 99",
            "999, true, 99"
    })
    void testUpdateCartQuantityBoundaries(int inputQty, boolean expectedPresent, int expectedQty) throws Exception {
        CartServlet servlet = new CartServlet();
        SessionHolder session = new SessionHolder();
        Map<Integer, CartItem> cart = new LinkedHashMap<>();
        cart.put(1, new CartItem(createProduct(1, "Burger ga", "39000"), 2));
        session.attributes.put("cart", cart);

        RequestHolder req = new RequestHolder(session);
        req.method = "POST";
        req.params.put("action", "update");
        req.params.put("qty_1", String.valueOf(inputQty));
        ResponseHolder resp = new ResponseHolder();

        servlet.service(req.proxy, resp.proxy);

        assertEquals("/WEB-INF/views/cart.jsp", req.forwardedPath);
        assertEquals(expectedPresent, cart.containsKey(1));
        if (expectedPresent) {
            assertEquals(expectedQty, cart.get(1).getQuantity());
        }
    }

    @Test
    @DisplayName("Xóa một sản phẩm khỏi giỏ hàng chỉ xóa đúng ID được chọn")
    void testRemoveSingleItemFromCart() throws Exception {
        CartServlet servlet = new CartServlet();
        SessionHolder session = new SessionHolder();
        Map<Integer, CartItem> cart = new LinkedHashMap<>();
        cart.put(1, new CartItem(createProduct(1, "Burger", "45000"), 1));
        cart.put(2, new CartItem(createProduct(2, "Pizza", "89000"), 2));
        session.attributes.put("cart", cart);

        RequestHolder req = new RequestHolder(session);
        req.params.put("action", "remove");
        req.params.put("id", "1");
        ResponseHolder resp = new ResponseHolder();

        servlet.service(req.proxy, resp.proxy);

        assertFalse(cart.containsKey(1));
        assertTrue(cart.containsKey(2));
        assertEquals("/WEB-INF/views/cart.jsp", req.forwardedPath);
    }

    @Test
    @DisplayName("Xóa toàn bộ giỏ hàng làm rỗng session cart")
    void testClearCart() throws Exception {
        CartServlet servlet = new CartServlet();
        SessionHolder session = new SessionHolder();
        Map<Integer, CartItem> cart = new LinkedHashMap<>();
        cart.put(1, new CartItem(createProduct(1, "Burger", "45000"), 3));
        session.attributes.put("cart", cart);

        RequestHolder req = new RequestHolder(session);
        req.params.put("action", "clear");
        ResponseHolder resp = new ResponseHolder();

        servlet.service(req.proxy, resp.proxy);

        assertTrue(cart.isEmpty());
        assertEquals("/WEB-INF/views/cart.jsp", req.forwardedPath);
    }

    @Test
    @DisplayName("CartItem tính đúng tổng tiền dòng (Price * Quantity)")
    void testCartItemLineTotal() {
        CartItem item = new CartItem(createProduct(3, "Tra dao", "29000"), 3);
        assertEquals(new BigDecimal("87000"), item.getLineTotal());
    }

    @Test
    @DisplayName("CartServlet ném ServletException khi ID xóa không phải số hợp lệ")
    void testRemoveInvalidIdThrowsServletException() {
        CartServlet servlet = new CartServlet();
        SessionHolder session = new SessionHolder();
        RequestHolder req = new RequestHolder(session);
        req.params.put("action", "remove");
        req.params.put("id", "abc");
        ResponseHolder resp = new ResponseHolder();

        assertThrows(ServletException.class, () -> servlet.service(req.proxy, resp.proxy));
    }
}
