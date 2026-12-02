package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * [Y4 - Tuần 3] Page Object Model cho trang đăng nhập Admin (/admin/login).
 * Các Locator khớp trực tiếp với admin-login.jsp của FOODGO.
 */
public class LoginPage extends BasePage {

    private final By txtUsername = By.name("username");
    private final By txtPassword = By.name("password");
    private final By btnLogin = By.cssSelector("form button");
    private final By lblErrorMessage = By.cssSelector("p.error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/admin/login");
        waitForVisibility(txtUsername);
    }

    public void enterUsername(String username) {
        type(txtUsername, username);
    }

    public void enterPassword(String password) {
        type(txtPassword, password);
    }

    public void clickLogin() {
        click(btnLogin);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(lblErrorMessage);
    }

    public String getErrorMessage() {
        return getText(lblErrorMessage);
    }
}
