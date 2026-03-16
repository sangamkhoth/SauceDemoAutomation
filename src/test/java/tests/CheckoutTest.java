package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckoutProcess() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage();
        productPage.addProductToCart("Sauce Labs Fleece Jacket");
        productPage.navigateToCart();

        CartPage cartPage = new CartPage();
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage();
        checkoutPage.enterCustomerInfo("John", "Doe", "12345");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isCheckoutComplete(), "Checkout complete message should be shown indicating success");
    }
}
