package pages;

import org.openqa.selenium.By;
import utils.DriverSetup;

public class ProductPage {

    // Locators
    private final By productsHeader = By.xpath("//span[text()='Products']");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");

    // Dynamic locators based on product name
    private By getAddToCartButton(String productName) {
        return By.xpath("//div[text()='" + productName + "']/../../..//button[text()='Add to cart']");
    }

    private By getRemoveButton(String productName) {
        return By.xpath("//div[text()='" + productName + "']/../../..//button[text()='Remove']");
    }

    public boolean isProductsPageDisplayed() {
        return DriverSetup.isDisplayed(productsHeader);
    }

    public void addProductToCart(String productName) {
        DriverSetup.click(getAddToCartButton(productName));
    }

    public void removeProductFromCart(String productName) {
        DriverSetup.click(getRemoveButton(productName));
    }

    public String getCartItemCount() {
        if (DriverSetup.isDisplayed(cartBadge)) {
            return DriverSetup.getText(cartBadge);
        }
        return "0"; // Cart badge disappears when empty
    }

    public void navigateToCart() {
        DriverSetup.click(cartIcon);
    }
}
