package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage extends BasePage{

    private final By totalPrice = By.className("summary_total_label");
    private final By finishBtn = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver){

        super(driver);
    }

    public double getTotalPrice(){

        return Double.parseDouble(getText(totalPrice).replace("Total: $",""));
    }

    public CheckoutCompletePage clickFinishBtn(){

        click(finishBtn);
        return new CheckoutCompletePage(driver);

    }

}
