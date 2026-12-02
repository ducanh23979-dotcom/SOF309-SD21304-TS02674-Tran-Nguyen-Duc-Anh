package com.poly.sof309.controllers;

import com.foodgo.controller.CheckoutServlet;
import com.foodgo.model.CartItem;
import com.foodgo.model.Product;
import com.foodgo.util.CheckoutValidator;
import com.poly.sof309.controllers.ServletTestHelper.RequestHolder;
import com.poly.sof309.controllers.ServletTestHelper.ResponseHolder;
import com.poly.sof309.controllers.ServletTestHelper.SessionHolder;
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
 * [Y3 - Tuần 2] Unit Test cho CheckoutServlet và CheckoutValidator.
 * Áp dụng ParameterizedTest (Lab 2), Exception Testing & Timeout (Lab 3).
 */
@Timeout(value = 2, unit = TimeUnit.SECONDS)
class CheckoutControllerTest {

    private Map<Integer, CartItem> createNonEmptyCart() {
        Product p = new Product();
        p.setId(1);
        p.setName("Hamburger bo pho mai");
        p.setPrice(new BigDecimal("45000"));
        Map<Integer, CartItem> cart = new LinkedHashMap<>();
        cart.put(1, new CartItem(p, 2));
        return cart;
    }

    @Test
    @DisplayName("GET /checkout khi giỏ hàng trống phải chuyển hướng về /cart")
    void testDoGetEmptyCartRedirectsToCart() throws Exception {
        CheckoutServlet servlet = new CheckoutServlet();
        SessionHolder session = new SessionHolder();
        RequestHolder req = new RequestHolder(session);
        req.method = "GET";
        ResponseHolder resp = new ResponseHolder();

        servlet.service(req.proxy, resp.proxy);

        assertEquals("/FOODGO/cart", resp.redirectLocation);
        assertNull(req.forwardedPath);
    }

    @Test
    @DisplayName("GET /checkout khi có sản phẩm phải forward đến checkout.jsp")
    void testDoGetWithCartForwardsToCheckoutView() throws Exception {
        CheckoutServlet servlet = new CheckoutServlet();
        SessionHolder session = new SessionHolder();
        session.attributes.put("cart", createNonEmptyCart());
        RequestHolder req = new RequestHolder(session);
        req.method = "GET";
        ResponseHolder resp = new ResponseHolder();

        servlet.service(req.proxy, resp.proxy);

        assertEquals("/WEB-INF/views/checkout.jsp", req.forwardedPath);
        assertNotNull(req.attributes.get("cart"));
    }

    @ParameterizedTest
    @DisplayName("POST /checkout kiểm tra phân vùng biên dữ liệu giao hàng không hợp lệ")
    @CsvSource({
            "'', '0901234567', '12 Nguyen Trai, Q1'",
            "'   ', '0901234567', '12 Nguyen Trai, Q1'",
            "'Nguyen Van A', '12345678', '12 Nguyen Trai, Q1'",
            "'Nguyen Van A', '0123456789012345', '12 Nguyen Trai, Q1'",
            "'Nguyen Van A', '090abc1234', '12 Nguyen Trai, Q1'",
            "'Nguyen Van A', '0901234567', ''"
    })
    void testDoPostInvalidInputSetsErrorAndReturnsCheckout(String name, String phone, String address) throws Exception {
        CheckoutServlet servlet = new CheckoutServlet();
        SessionHolder session = new SessionHolder();
        session.attributes.put("cart", createNonEmptyCart());

        RequestHolder req = new RequestHolder(session);
        req.method = "POST";
        req.params.put("name", name);
        req.params.put("phone", phone);
        req.params.put("address", address);
        ResponseHolder resp = new ResponseHolder();

        servlet.service(req.proxy, resp.proxy);

        assertNotNull(req.attributes.get("error"), "Phải gán thông báo lỗi khi dữ liệu không hợp lệ");
        assertEquals("/WEB-INF/views/checkout.jsp", req.forwardedPath);
    }

    @ParameterizedTest
    @DisplayName("CheckoutValidator kiểm tra các giá trị biên độ dài số điện thoại (9 - 15 ký tự)")
    @CsvSource({
            "'01234567', false",
            "'012345678', true",
            "'+84 901 234 567', true",
            "'0123456789012345', false"
    })
    void testPhoneBoundaryValidation(String phone, boolean expectedValid) {
        if (expectedValid) {
            assertDoesNotThrow(() -> CheckoutValidator.validate("Nguyen Van A", phone, "TP HCM", false));
        } else {
            assertThrows(IllegalArgumentException.class,
                    () -> CheckoutValidator.validate("Nguyen Van A", phone, "TP HCM", false));
        }
    }

    @Test
    @DisplayName("CheckoutValidator ném IllegalArgumentException khi giỏ hàng trống")
    void testEmptyCartThrowsException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> CheckoutValidator.validate("Nguyen Van A", "0901234567", "TP HCM", true));
        assertTrue(ex.getMessage().contains("Giỏ hàng"));
    }
}
