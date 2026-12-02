
package com.poly.sof309.controllers;

import com.foodgo.util.PasswordUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {

    @Test
    @DisplayName("Mật khẩu đúng phải xác thực thành công")
    void testVerifyCorrectPassword() throws Exception {
        String password = "Admin123";
        String hashed = PasswordUtil.hash(password);

        assertTrue(PasswordUtil.verify(password, hashed));
    }

    @Test
    @DisplayName("Mật khẩu sai phải xác thực thất bại")
    void testVerifyWrongPassword() throws Exception {
        String hashed = PasswordUtil.hash("Admin123");

        assertFalse(PasswordUtil.verify("Wrong123", hashed));
    }

    @ParameterizedTest
    @CsvSource({
            "'', false",
            "'wrongPassword', false",
            "'Admin123', true"
    })
    @DisplayName("Kiểm tra nhiều trường hợp xác thực mật khẩu")
    void testPasswordValidation(String password, boolean expected)
            throws Exception {

        String hashed = PasswordUtil.hash("Admin123");

        assertEquals(expected, PasswordUtil.verify(password, hashed));
    }

    @Test
    @DisplayName("Hash mật khẩu phải tạo ra chuỗi hợp lệ")
    void testHashPassword() throws Exception {
        String hashed = PasswordUtil.hash("Admin123");

        assertNotNull(hashed);
        assertTrue(hashed.contains(":"));
        assertNotEquals("Admin123", hashed);
    }

    @Test
    @DisplayName("Hash hai lần phải tạo ra salt khác nhau")
    void testHashProducesDifferentValues() throws Exception {
        String first = PasswordUtil.hash("Admin123");
        String second = PasswordUtil.hash("Admin123");

        assertNotEquals(first, second);
    }

    @Test
    @DisplayName("Hash không hợp lệ phải trả về false")
    void testInvalidHash() throws Exception {
        assertFalse(PasswordUtil.verify("Admin123", "salt:%%%"));
    }
}
