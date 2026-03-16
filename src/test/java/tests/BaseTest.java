package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverSetup;

public class BaseTest {
    @BeforeMethod
    public void setup() {
        DriverSetup.setupDriver();
    }

    @AfterMethod
    public void teardown() {
        DriverSetup.quitDriver();
    }
}
