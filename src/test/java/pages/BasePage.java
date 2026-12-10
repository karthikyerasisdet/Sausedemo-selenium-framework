package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    WebDriver driver;
    WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void sendKeys(By locator, String input){

        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ele.clear();
        ele.sendKeys(input);
    }

    public void click(By locator){

      wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public String getText(By locator){

       return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
}
