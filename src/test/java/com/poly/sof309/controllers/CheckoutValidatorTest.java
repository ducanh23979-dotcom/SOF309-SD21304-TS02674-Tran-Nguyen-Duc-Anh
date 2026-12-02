
package com.poly.sof309.controllers;

import com.foodgo.util.CheckoutValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CheckoutValidatorTest {

    @ParameterizedTest
    @CsvSource({
            "'012345678', true",
            "'0123456789', true",
            "'+84912345678', true",
            "'12345678', false",
            "'abcdefghij', false",
            "'', false"
    })
    @DisplayName("Kiểm tra định dạng số điện thoại")
    void testPhoneValidation(String phone, boolean expected) {

        if (expected) {
            assertDoesNotThrow(() -> CheckoutValidator.validate("Nguyen Van A", phone,
                    "TP Ho Chi Minh", false));
        } else {
            assertThrows(IllegalArgumentException.class, () -> CheckoutValidator.validate("Nguyen Van A", phone,
                    "TP Ho Chi Minh", false));
        }
    }

    @Test
    @DisplayName("Tên khách hàng không được để trống")
    void testEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> CheckoutValidator.validate("", "0912345678",
                "TP Ho Chi Minh", false));
    }

    @Test
    @DisplayName("Địa chỉ không được để trống")
    void testEmptyAddress() {
        assertThrows(IllegalArgumentException.class, () -> CheckoutValidator.validate("Nguyen Van A", "0912345678",
                "", false));
    }

    @Test
    @DisplayName("Giỏ hàng không được trống")
    void testEmptyCart() {
        assertThrows(IllegalArgumentException.class, () -> CheckoutValidator.validate("Nguyen Van A", "0912345678",
                "TP Ho Chi Minh", true));
    }

    @Test
    @DisplayName("Thông tin đặt hàng hợp lệ")
    void testValidCheckout() {
        assertDoesNotThrow(() -> CheckoutValidator.validate("Nguyen Van A", "0912345678",
                "TP Ho Chi Minh", false));
    }
}
