package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * [Y4 - Tuần 3] Page Object Model cho trang quản trị sản phẩm & đơn hàng (/admin).
 */
public class AdminPage extends BasePage {

    private final By cboCategoryId = By.name("categoryId");
    private final By txtProductName = By.name("name");
    private final By txtPrice = By.name("price");
    private final By txtStock = By.name("stock");
    private final By txtImageUrl = By.name("imageUrl");
    private final By txtDescription = By.name("description");
    private final By btnSaveProduct = By.xpath("//form[.//input[@name='action' and @value='save']]//button[@type='submit']");
    private final By tabActiveProducts = By.cssSelector("a[href*='status=active'] button");
    private final By tabHiddenProducts = By.cssSelector("a[href*='status=hidden'] button");
    private final By lnkLogout = By.cssSelector("a[href*='/admin/logout']");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/admin");
        waitForVisibility(txtProductName);
    }

    public void createProduct(String categoryName, String name, String price, String stock, String imageUrl, String description) {
        if (categoryName != null && !categoryName.isBlank()) {
            selectByVisibleText(cboCategoryId, categoryName);
        }
        type(txtProductName, name);
        type(txtPrice, price);
        type(txtStock, stock);
        type(txtImageUrl, imageUrl);
        type(txtDescription, description);
        click(btnSaveProduct);
    }

    public void switchToActiveTab() {
        click(tabActiveProducts);
    }

    public void switchToHiddenTab() {
        click(tabHiddenProducts);
    }

    public boolean isProductInTable(String productName) {
        By rowLocator = By.xpath("//table[1]//tr[td[normalize-space()='" + productName + "']]");
        return isDisplayed(rowLocator);
    }

    public void hideProduct(String productName) {
        By hideBtn = By.xpath("//table[1]//tr[td[normalize-space()='" + productName + "']]//button[contains(@class,'danger')]");
        click(hideBtn);
        acceptAlertIfPresent();
    }

    public void restoreProduct(String productName) {
        By restoreBtn = By.xpath("//table[1]//tr[td[normalize-space()='" + productName + "']]//button[contains(normalize-space(),'Khôi phục')]");
        click(restoreBtn);
        acceptAlertIfPresent();
    }

    public void logout() {
        click(lnkLogout);
    }
}
