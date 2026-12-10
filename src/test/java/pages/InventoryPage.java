package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class InventoryPage extends BasePage{

    private final By pageHeader = By.className("title");
    private final By productCards = By.className("inventory_item_description");
    private final By productNames = By.className("inventory_item_name");
    private final By addToCart = By.cssSelector("[id ^= 'add-to-cart']");
    private final By remove = By.cssSelector("[id ^= 'remove']");
    private final By shoppingCartBadge = By.className("shopping_cart_badge");
    private final By cartButton = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver){

       super(driver);
    }

    public String getPageHeader(){

        return getText(pageHeader);
    }

    private WebElement findProductCard(String productName) {
        try {
            return wait.until(d -> {
                for (WebElement card : d.findElements(productCards)) {
                    if (card.findElement(productNames).getText().equalsIgnoreCase(productName)) {
                        return card;
                    }
                }
                return null;
            });
        } catch (TimeoutException e) {
            throw new TimeoutException("Product not found: " + productName, e);
        }
    }

    public void addToCart(String productName){

        WebElement targetCard = findProductCard(productName);
        wait.until(ExpectedConditions.elementToBeClickable(targetCard.findElement(addToCart))).click();
    }

    public boolean isRemoveVisible(String productName){

        WebElement targetCard = findProductCard(productName);
        return wait.until(ExpectedConditions.visibilityOf(targetCard.findElement(remove))).isDisplayed();
    }


    public int getCartBadgeCount(){
        List<WebElement> cartItems = driver.findElements(shoppingCartBadge);
        if(cartItems.isEmpty()){
            return 0;
        }
        return Integer.parseInt(cartItems.getFirst().getText());
    }

    public CartPage goToCart(){

        wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
        return new CartPage(driver);
    }
}
