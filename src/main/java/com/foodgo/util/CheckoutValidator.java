
package com.foodgo.util;

public final class CheckoutValidator {

    private CheckoutValidator() {
    }

    public static void validate(
            String name,
            String phone,
            String address,
            boolean cartEmpty) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên khách hàng không được để trống");
        }

        if (phone == null || !phone.matches("[0-9+ .-]{9,15}")) {
            throw new IllegalArgumentException("Số điện thoại không hợp lệ");
        }

        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Địa chỉ không được để trống");
        }

        if (cartEmpty) {
            throw new IllegalArgumentException("Giỏ hàng không được trống");
        }
    }
}
