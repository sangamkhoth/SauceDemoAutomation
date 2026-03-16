package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test
    public void testCartValidation() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage();
        productPage.addProductToCart("Sauce Labs Bike Light");
        productPage.navigateToCart();

        CartPage cartPage = new CartPage();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page should be displayed");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Bike Light"), "Product should be present in the cart validation");
        
        cartPage.removeProduct("Sauce Labs Bike Light");
        Assert.assertFalse(cartPage.isProductInCart("Sauce Labs Bike Light"), "Product should be removed from the cart");
    }
}
