package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "User was not redirected to inventory page!");
    }

    @Test
    public void testLockedOutUserShowsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains("Sorry, this user has been locked out"),
                "Expected lockout error message did not appear!");
    }
}