package pages;

import org.openqa.selenium.By;
import utils.DriverSetup;

public class CheckoutPage {

    // Checkout Step 1: Your Information
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");

    // Checkout Step 2: Overview
    private final By finishButton = By.id("finish");

    // Checkout Step 3: Complete
    private final By completeHeader = By.className("complete-header");

    public void enterCustomerInfo(String firstName, String lastName, String postalCode) {
        DriverSetup.sendKeys(firstNameInput, firstName);
        DriverSetup.sendKeys(lastNameInput, lastName);
        DriverSetup.sendKeys(postalCodeInput, postalCode);
    }

    public void clickContinue() {
        DriverSetup.click(continueButton);
    }

    public void clickFinish() {
        DriverSetup.click(finishButton);
    }

    public String getCompleteMessage() {
        return DriverSetup.getText(completeHeader);
    }
    
    public boolean isCheckoutComplete() {
        return getCompleteMessage().contains("Thank you for your order!");
    }
}
