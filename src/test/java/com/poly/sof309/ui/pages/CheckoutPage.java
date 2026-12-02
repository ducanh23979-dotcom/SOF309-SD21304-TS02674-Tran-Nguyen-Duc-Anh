package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * [Y4 - Tuần 3] Page Object Model cho trang đặt hàng (/checkout) và kết quả (/success).
 */
public class CheckoutPage extends BasePage {

    private final By txtName = By.name("name");
    private final By txtPhone = By.name("phone");
    private final By txtAddress = By.name("address");
    private final By txtNote = By.name("note");
    private final By btnConfirmOrder = By.cssSelector("form button[type='submit']");
    private final By lblError = By.cssSelector("p.error");
    private final By lblSuccessHeading = By.cssSelector(".success h1");
    private final By lblOrderId = By.cssSelector(".success strong");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillOrderForm(String name, String phone, String address, String note) {
        type(txtName, name);
        type(txtPhone, phone);
        type(txtAddress, address);
        type(txtNote, note);
    }

    public void clickConfirmOrder() {
        click(btnConfirmOrder);
    }

    public void placeOrder(String name, String phone, String address, String note) {
        fillOrderForm(name, phone, address, note);
        clickConfirmOrder();
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(lblError);
    }

    public String getErrorMessage() {
        return getText(lblError);
    }

    public boolean isOrderSuccessDisplayed() {
        return isDisplayed(lblSuccessHeading);
    }

    public String getCreatedOrderId() {
        return getText(lblOrderId);
    }
}
