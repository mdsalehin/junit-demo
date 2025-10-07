import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AcceptCookiesExample
{
    public static void main(String[] args)
    {
        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "D:\\path\\to\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.digitalunite.com/practice-webform-learners");

        // Wait up to 10 seconds for the Accept All Cookies button to appear, then click it
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();

        // Now you can continue with the rest of your test
        System.out.println("Cookies accepted automatically.");

        driver.quit();
    }
}
