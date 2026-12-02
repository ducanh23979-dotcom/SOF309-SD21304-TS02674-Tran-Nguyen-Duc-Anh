package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * [Y4 - Tuần 3] Page Object Model cho trang giỏ hàng FOODGO (/cart).
 */
public class CartPage extends BasePage {

    private final By emptyPanel = By.xpath("//div[contains(@class,'panel') and contains(.,'Giỏ hàng đang trống')]");
    private final By quantityInputs = By.cssSelector("input[name^='qty_']");
    private final By btnUpdateCart = By.cssSelector("button.secondary");
    private final By btnProceedCheckout = By.cssSelector("a[href*='/checkout']");
    private final By lnkClearCart = By.cssSelector("a[href*='action=clear']");
    private final By lnkRemoveFirst = By.cssSelector("a[href*='action=remove']");
    private final By lblTotalPrice = By.cssSelector("p.price");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/cart");
    }

    public boolean isCartEmpty() {
        return isDisplayed(emptyPanel);
    }

    public int getItemRowCount() {
        return findAll(quantityInputs).size();
    }

    public void setFirstItemQuantity(int quantity) {
        type(quantityInputs, String.valueOf(quantity));
    }

    public String getFirstItemQuantity() {
        return waitForVisibility(quantityInputs).getAttribute("value");
    }

    public void clickUpdateCart() {
        click(btnUpdateCart);
    }

    public void clickProceedToCheckout() {
        click(btnProceedCheckout);
    }

    public void clickClearCart() {
        click(lnkClearCart);
    }

    public void removeFirstItem() {
        click(lnkRemoveFirst);
    }

    public String getTotalPriceText() {
        return getText(lblTotalPrice);
    }
}
