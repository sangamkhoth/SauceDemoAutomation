package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login("standard_user", "secret_sauce");
        
        ProductPage productPage = new ProductPage();
        Assert.assertTrue(productPage.isProductsPageDisplayed(), "Products page should be displayed after valid login");
    }

    @Test
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login("locked_out_user", "secret_sauce");
        
        Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Sorry, this user has been locked out."), "Error message should be displayed for locked out user");
    }
    
    @Test
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login("standard_user", "invalid_password");
        
        Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Username and password do not match any user in this service"), "Error message should be displayed for invalid password");
    }
}
