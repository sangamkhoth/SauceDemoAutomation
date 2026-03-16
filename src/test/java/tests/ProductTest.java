package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void testAddAndRemoveProductFromCart() {
        // Login first
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login("standard_user", "secret_sauce");
        
        // Add product
        ProductPage productPage = new ProductPage();
        Assert.assertTrue(productPage.isProductsPageDisplayed(), "Should be on Products page");
        productPage.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(productPage.getCartItemCount(), "1", "Cart count should be 1 after adding an item");
        
        // Remove product
        productPage.removeProductFromCart("Sauce Labs Backpack");
        Assert.assertEquals(productPage.getCartItemCount(), "0", "Cart count should be 0 after removing the item");
    }
}
