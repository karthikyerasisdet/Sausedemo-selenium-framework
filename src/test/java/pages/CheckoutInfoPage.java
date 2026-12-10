package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInfoPage extends BasePage{

    public CheckoutInfoPage(WebDriver driver){
        super(driver);
    }

    private final By checkoutInfoPageLabel = By.className("title");
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By continueBtn = By.id("continue");

    public boolean isLandedOnCheckoutInfoPage(){
        return getText(checkoutInfoPageLabel).equalsIgnoreCase("Checkout: Your Information");
    }

    public void enterPersonalDetails(String firstName, String lastName, String postalCode){

        sendKeys(firstNameInput,firstName);
        sendKeys(lastNameInput,lastName);
        sendKeys(postalCodeInput,postalCode);
    }

    public String getErrorMessage(){

        return getText(errorMessage);
    }

    public CheckoutOverviewPage clickContinue(){

        click(continueBtn);
        return new CheckoutOverviewPage(driver);
    }

}
