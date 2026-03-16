package pages;

import org.openqa.selenium.By;
import utils.DriverSetup;

public class LoginPage {

    // Locators
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    public void navigateToLoginPage() {
        DriverSetup.navigateTo("https://www.saucedemo.com");
    }

    public void enterUsername(String username) {
        DriverSetup.sendKeys(usernameInput, username);
    }

    public void enterPassword(String password) {
        DriverSetup.sendKeys(passwordInput, password);
    }

    public void clickLogin() {
        DriverSetup.click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return DriverSetup.getText(errorMessage);
    }
}
