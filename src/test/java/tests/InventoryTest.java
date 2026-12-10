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
    public void testCartBadgeCount(){

        Assert.assertTrue(inventoryPage.getPageHeader().contains("Products"),"Page not redirected to Inventory page from Login page");
        inventoryPage.addToCart("Sauce Labs Backpack");

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1, "Cart Badge not in sync with Add to cart btn");
    }

}
