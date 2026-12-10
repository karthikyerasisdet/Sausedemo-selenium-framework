package other;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Properties;

public class warehouse {

    static String email = "karthikrockzz123456@gmail.com";
    static String pass = "Karthik#2025";

    public static void main() throws InterruptedException, MessagingException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://job-talent.firstwork.com/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        String firstWindow = driver.getWindowHandle();

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[aria-label='Use Password']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[type='email']"))).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[type='password']"))).sendKeys(pass);
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[aria-label='Login']"))).click();

//        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[aria-label='Book a slot']"))).click();

//        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
//
//        for (String s : driver.getWindowHandles()){
//            if(!firstWindow.equals(s)){
//                driver.switchTo().window(s);
//            }
//        }


        int cycle =0;
        while(true){

            driver.navigate().refresh();
            System.out.println("Refreshed");
            Thread.sleep(Duration.ofSeconds(60));
            cycle++;
            System.out.println("Cycle: "+cycle);

            try {
                if(!wait.until(ExpectedConditions.presenceOfElementLocated
                                (By.cssSelector("[data-slot = 'empty-icon']"))).isDisplayed()){

                }
            }catch (NoSuchElementException e){
                int i = 0;
                while(i<2){
                    sendEmail();
                    Thread.sleep(Duration.ofSeconds(5));
                    i++;
                }
                break;
            } catch (TimeoutException e) {
                int i = 0;
                while(i<2){
                    sendEmail();
                    Thread.sleep(Duration.ofSeconds(5));
                    i++;
                }
                break;
            }

        }

    }

    public static void sendEmail() {
        final String username = "orderkarthik@gmail.com";
        final String password = "jzwfcbfbjbxmakov"; // Use an App Password, not your account password

        // 1. Configure SMTP server properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // 2. Create a Session with authentication
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            // 3. Build the message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse("karthikreddyken@gmail.com"));
            message.setSubject("Book Slot");
            message.setText("Slot Open");

            // 4. Send it
            Transport.send(message);
            System.out.println("Email sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }



}
