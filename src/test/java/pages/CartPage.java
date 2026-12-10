package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage extends BasePage{

    private final By cartPageLabel = By.className("title");
    private final By cartProductCard = By.className("cart_item_label");
    private final By cartProductName = By.className("inventory_item_name");
    private final By removeBtn = By.cssSelector("[id ^= 'remove']");
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getCartPageLabel(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartPageLabel)).getText();
    }

    public boolean isProductInCart(String productName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartPageLabel));
        for (WebElement cartItem : driver.findElements(cartProductCard)){
            if(cartItem.findElement(cartProductName).getText().equalsIgnoreCase(productName)){
                return true;
            }
        }
        return false;
    }

    public void removeProduct(String productName){

        List<WebElement> cartItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartProductCard));
        if (isProductInCart(productName)){
            for (WebElement ele : cartItems){
                if(ele.findElement(cartProductName).getText().equalsIgnoreCase(productName)){
                    wait.until(ExpectedConditions.elementToBeClickable(ele.findElement(removeBtn))).click();
                    wait.until(ExpectedConditions.invisibilityOf(ele));
                    return;
                }
            }
        }
        throw new IllegalStateException("Not found product: "+productName);
    }


    public CheckoutInfoPage clickCheckOut(){
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
        return new CheckoutInfoPage(driver);
    }

}
