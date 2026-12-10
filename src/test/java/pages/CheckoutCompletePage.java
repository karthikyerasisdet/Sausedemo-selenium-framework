package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage{

    private final By checkoutCompletePageHeader = By.className("title");
    private final By orderConfirmationHeader = By.className("complete-header");
    private final By backToProductsPageBtn = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver){
        super(driver);
    }

    public boolean isLandedOnCheckoutCompletePage(){

        return getText(checkoutCompletePageHeader).equalsIgnoreCase("Checkout: Complete!");
    }

    public String getConfirmationHeader(){

        return getText(orderConfirmationHeader);
    }

    public InventoryPage clickBackToProductsPageBtn(){

        click(backToProductsPageBtn);
        return new InventoryPage(driver);
    }

}
