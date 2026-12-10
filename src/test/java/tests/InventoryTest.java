package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void login(){

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user","secret_sauce");
        inventoryPage = new InventoryPage(driver);
    }

    @Test
    public void testAddToCart(){

        Assert.assertTrue(inventoryPage.getPageHeader().contains("Products"),"Page not redirected to Inventory page from Login page");
        inventoryPage.addToCart("Sauce Labs Backpack");

        Assert.assertTrue(inventoryPage.isRemoveVisible("Sauce Labs Backpack"),"Remove button for the product is not displayed");
    }

    @Test
    public void testCartBadgeUpdates() {
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 0, "Cart should start empty");

        inventoryPage.addToCart("Sauce Labs Backpack");
        Assert.assertTrue(inventoryPage.waitForCartBadgeCount(1), "Badge did not update to 1 after adding first item");

        inventoryPage.addToCart("Sauce Labs Bike Light");
        Assert.assertTrue(inventoryPage.waitForCartBadgeCount(2), "Badge did not increment to 2 after adding second item");

        inventoryPage.removeFromCart("Sauce Labs Backpack");
        Assert.assertTrue(inventoryPage.waitForCartBadgeCount(1), "Badge did not decrement to 1 after removing one item");

        inventoryPage.removeFromCart("Sauce Labs Bike Light");
        Assert.assertTrue(inventoryPage.waitForCartBadgeCount(0), "Badge did not disappear after removing all items");
    }

}
