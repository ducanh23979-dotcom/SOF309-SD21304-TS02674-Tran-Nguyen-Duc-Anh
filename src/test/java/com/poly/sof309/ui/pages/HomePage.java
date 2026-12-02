package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * [Y4 - Tuần 3] Page Object Model cho trang chủ thực đơn FOODGO (/home).
 */
public class HomePage extends BasePage {

    private final By txtKeyword = By.name("q");
    private final By cboCategory = By.name("category");
    private final By btnSearch = By.cssSelector("form.filters button");
    private final By productCards = By.cssSelector(".grid .card");
    private final By productTitles = By.cssSelector(".grid .card h3");
    private final By firstAddToCartBtn = By.cssSelector(".grid .card a.btn");
    private final By emptyMessage = By.xpath("//p[contains(text(),'Không tìm thấy món ăn phù hợp')]");
    private final By navCart = By.cssSelector("header nav a[href*='/cart']");
    private final By navOrders = By.cssSelector("header nav a[href*='/orders']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/");
        waitForVisibility(txtKeyword);
    }

    public void search(String keyword) {
        type(txtKeyword, keyword);
        click(btnSearch);
    }

    public void filterByCategoryValue(String categoryId) {
        selectByValue(cboCategory, categoryId);
        click(btnSearch);
    }

    public void filterByCategoryName(String categoryName) {
        selectByVisibleText(cboCategory, categoryName);
        click(btnSearch);
    }

    public int getProductCount() {
        return findAll(productCards).size();
    }

    public List<String> getProductNames() {
        return findAll(productTitles).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .collect(Collectors.toList());
    }

    public void addFirstProductToCart() {
        click(firstAddToCartBtn);
    }

    public void addProductToCartByName(String productName) {
        By addLink = By.xpath(
                "//article[contains(@class,'card') and .//h3[contains(normalize-space(),'" + productName + "')]]//a[contains(@class,'btn')]"
        );
        click(addLink);
    }

    public boolean isEmptyResultMessageDisplayed() {
        return isDisplayed(emptyMessage);
    }

    public void goToCart() {
        click(navCart);
    }

    public void goToOrders() {
        click(navOrders);
    }
}
