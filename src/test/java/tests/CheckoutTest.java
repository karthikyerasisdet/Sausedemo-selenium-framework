package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckoutComplete(){

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage
                .login("standard_user","secret_sauce");

        Assert.assertTrue(inventoryPage.getPageHeader()
                .equalsIgnoreCase("Products"), "Not redirected to Products page");

        inventoryPage.addToCart("Sauce Labs Backpack");
        CartPage cartPage = inventoryPage.goToCart();
//        Assert.assertTrue();

    }

}
