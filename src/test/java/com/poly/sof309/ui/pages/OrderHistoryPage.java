package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * [Y4 - Tuần 3] Page Object Model cho trang tra cứu đơn hàng (/orders).
 */
public class OrderHistoryPage extends BasePage {

    private final By txtPhone = By.name("phone");
    private final By btnLookup = By.cssSelector("form button");
    private final By orderRows = By.cssSelector("table tr");
    private final By notFoundMessage = By.xpath("//p[contains(text(),'Không tìm thấy đơn hàng')]");

    public OrderHistoryPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/orders");
        waitForVisibility(txtPhone);
    }

    public void lookupByPhone(String phone) {
        type(txtPhone, phone);
        click(btnLookup);
    }

    public int getOrderCount() {
        int rows = findAll(orderRows).size();
        return Math.max(0, rows - 1);
    }

    public boolean isNotFoundMessageDisplayed() {
        return isDisplayed(notFoundMessage);
    }
}
