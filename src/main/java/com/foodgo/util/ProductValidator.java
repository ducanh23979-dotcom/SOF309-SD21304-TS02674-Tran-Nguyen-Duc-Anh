package com.foodgo.util;

import java.math.BigDecimal;
import java.util.Set;

/**
 * Kiểm tra dữ liệu đầu vào cho chức năng quản trị sản phẩm và đơn hàng.
 */
public final class ProductValidator {

    private static final Set<String> VALID_ORDER_STATUSES = Set.of(
            "PENDING", "CONFIRMED", "DELIVERING", "COMPLETED", "CANCELLED"
    );

    private ProductValidator() {
    }

    public static void validate(String name, BigDecimal price, int stock) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống");
        }
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn hoặc bằng 0");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Tồn kho phải lớn hơn hoặc bằng 0");
        }
    }

    public static void validateOrderStatus(String status) {
        if (status == null || !VALID_ORDER_STATUSES.contains(status)) {
            throw new IllegalArgumentException("Trạng thái đơn hàng không hợp lệ");
        }
    }
}
