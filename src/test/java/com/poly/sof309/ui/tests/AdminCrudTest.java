package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.AdminPage;
import com.poly.sof309.ui.pages.LoginPage;
import com.poly.sof309.ui.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * [Y4 - Tuần 4] Kiểm thử luồng quản trị CRUD sản phẩm có ràng buộc phụ thuộc (dependsOnMethods).
 * Luồng: Đăng nhập Admin -> Thêm sản phẩm mới -> Ẩn sản phẩm -> Khôi phục sản phẩm.
 */
public class AdminCrudTest {

    private final String baseUrl = System.getProperty("baseUrl", "http://localhost:8080/FOODGO");
    private final String testProductName = "Burger Selenium Test";
    private WebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUpClass() {
        driver = DriverManager.initDriver();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        DriverManager.quitDriver();
    }

    @Test(groups = "smoke", description = "Đăng nhập Admin để thực hiện luồng CRUD")
    public void testAdminLoginForCrud() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login("admin", "Admin@123");

        Assert.assertTrue(driver.getCurrentUrl().contains("/admin") && !driver.getCurrentUrl().contains("/admin/login"),
                "Phải đăng nhập vào được trang /admin");
    }

    @Test(groups = "regression", dependsOnMethods = {"testAdminLoginForCrud"},
          description = "Thêm sản phẩm mới vào danh mục đang kinh doanh")
    public void testCreateProductSuccess() {
        AdminPage adminPage = new AdminPage(driver);
        adminPage.createProduct(
                "Burger",
                testProductName,
                "55000",
                "25",
                "https://placehold.co/500x300?text=FOODGO",
                "San pham tao boi Selenium POM"
        );

        Assert.assertTrue(adminPage.isProductInTable(testProductName),
                "Sản phẩm mới thêm phải hiển thị trong tab Đang kinh doanh");
    }

    @Test(groups = "regression", dependsOnMethods = {"testCreateProductSuccess"},
          description = "Ẩn sản phẩm vừa tạo rồi khôi phục lại")
    public void testHideAndRestoreProduct() {
        AdminPage adminPage = new AdminPage(driver);
        adminPage.hideProduct(testProductName);

        adminPage.switchToHiddenTab();
        Assert.assertTrue(adminPage.isProductInTable(testProductName),
                "Sản phẩm sau khi ẩn phải xuất hiện trong tab Đã ẩn");

        adminPage.restoreProduct(testProductName);
        adminPage.switchToActiveTab();
        Assert.assertTrue(adminPage.isProductInTable(testProductName),
                "Sản phẩm sau khi khôi phục phải quay lại tab Đang kinh doanh");
    }
}
