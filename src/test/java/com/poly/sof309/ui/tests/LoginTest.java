package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * [Y4 - Tuần 3 & 4] Kịch bản kiểm thử đăng nhập Admin FOODGO bằng Selenium POM + TestNG DataProvider.
 */
public class LoginTest extends BaseUITest {

    @DataProvider(name = "loginAccounts")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"admin", "Admin@123", true},
                {"admin", "WrongPass@123", false},
                {"unknownUser", "123456", false}
        };
    }

    @Test(dataProvider = "loginAccounts", groups = "smoke",
          description = "Kiểm thử đăng nhập Admin FOODGO theo bộ dữ liệu DataProvider")
    public void testAdminLoginDataDriven(String username, String password, boolean expectedSuccess) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.open(baseUrl);
        loginPage.login(username, password);

        String currentUrl = getDriver().getCurrentUrl();
        if (expectedSuccess) {
            Assert.assertTrue(currentUrl.contains("/admin") && !currentUrl.contains("/admin/login"),
                    "Đăng nhập hợp lệ phải chuyển hướng vào trang quản trị /admin, nhưng URL là: " + currentUrl);
        } else {
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Đăng nhập sai phải hiển thị thông báo lỗi trên trang /admin/login");
            Assert.assertFalse(loginPage.getErrorMessage().isBlank(),
                    "Nội dung thông báo lỗi không được để trống");
        }
    }
}
