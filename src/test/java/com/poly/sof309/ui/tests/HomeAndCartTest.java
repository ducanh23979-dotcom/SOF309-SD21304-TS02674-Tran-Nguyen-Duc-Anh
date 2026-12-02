package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.CartPage;
import com.poly.sof309.ui.pages.CheckoutPage;
import com.poly.sof309.ui.pages.HomePage;
import com.poly.sof309.ui.pages.OrderHistoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * [Y4 - Tuần 3 & 4] Kịch bản kiểm thử luồng khách hàng: Trang chủ, Tìm kiếm, Giỏ hàng, Checkout & Tra cứu đơn.
 */
public class HomeAndCartTest extends BaseUITest {

    @Test(groups = "smoke", description = "Trang chủ hiển thị danh sách món ăn đang kinh doanh")
    public void testHomeDisplaysProducts() {
        HomePage homePage = new HomePage(getDriver());
        homePage.open(baseUrl);

        Assert.assertTrue(homePage.getProductCount() > 0,
                "Trang chủ FOODGO phải hiển thị ít nhất 1 món ăn");
    }

    @Test(groups = "smoke", description = "Tìm kiếm món ăn theo từ khóa 'burger'")
    public void testSearchBurgerProduct() {
        HomePage homePage = new HomePage(getDriver());
        homePage.open(baseUrl);
        homePage.search("burger");

        List<String> names = homePage.getProductNames();
        Assert.assertFalse(names.isEmpty(), "Phải tìm thấy ít nhất 1 món ăn chứa từ khóa 'burger'");
        boolean hasBurger = names.stream().anyMatch(n -> n.toLowerCase().contains("burger"));
        Assert.assertTrue(hasBurger, "Kết quả tìm kiếm phải có món chứa 'burger'");
    }

    @Test(groups = "regression", description = "Thêm món vào giỏ và cập nhật số lượng thành 2")
    public void testAddAndUpdateCartQuantity() {
        HomePage homePage = new HomePage(getDriver());
        homePage.open(baseUrl);
        homePage.addFirstProductToCart();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertFalse(cartPage.isCartEmpty(), "Giỏ hàng sau khi thêm món không được trống");
        cartPage.setFirstItemQuantity(2);
        cartPage.clickUpdateCart();

        Assert.assertEquals(cartPage.getFirstItemQuantity(), "2",
                "Số lượng sản phẩm trong giỏ phải được cập nhật thành 2");
    }

    @Test(groups = "regression", description = "Đặt hàng thành công và tra cứu đơn theo số điện thoại")
    public void testCheckoutAndOrderLookup() {
        HomePage homePage = new HomePage(getDriver());
        homePage.open(baseUrl);
        homePage.addFirstProductToCart();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickProceedToCheckout();

        String phone = "0901234567";
        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.placeOrder("Nguyen Van A", phone, "12 Nguyen Trai, Quan 1", "Giao nhanh");

        Assert.assertTrue(checkoutPage.isOrderSuccessDisplayed(),
                "Đặt hàng hợp lệ phải hiển thị trang xác nhận thành công");
        Assert.assertTrue(checkoutPage.getCreatedOrderId().startsWith("#"),
                "Mã đơn hàng phải hiển thị dạng #<id>");

        OrderHistoryPage historyPage = new OrderHistoryPage(getDriver());
        historyPage.open(baseUrl);
        historyPage.lookupByPhone(phone);
        Assert.assertTrue(historyPage.getOrderCount() > 0,
                "Tra cứu đơn hàng theo số điện thoại vừa đặt phải trả về ít nhất 1 đơn");
    }
}
