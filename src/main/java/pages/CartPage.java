package pages;

import org.openqa.selenium.By;
import utils.DriverSetup;

public class CartPage {

    // Locators
    private final By yourCartHeader = By.xpath("//span[text()='Your Cart']");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    private By getProductInCart(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
    }

    private By getRemoveButton(String productName) {
        return By.xpath("//div[text()='" + productName + "']/../..//button[text()='Remove']");
    }

    public boolean isCartPageDisplayed() {
        return DriverSetup.isDisplayed(yourCartHeader);
    }

    public boolean isProductInCart(String productName) {
        return DriverSetup.isDisplayed(getProductInCart(productName));
    }

    public void removeProduct(String productName) {
        DriverSetup.click(getRemoveButton(productName));
    }

    public void clickCheckout() {
        DriverSetup.click(checkoutButton);
    }

    public void clickContinueShopping() {
        DriverSetup.click(continueShoppingButton);
    }
}
