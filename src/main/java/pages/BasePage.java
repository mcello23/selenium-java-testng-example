package pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected BasePage(WebDriver driver){ this.driver = driver; this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); }
    protected void click(By by){ wait.until(ExpectedConditions.elementToBeClickable(by)).click(); }
    protected void type(By by, String value){ WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(by)); e.clear(); e.sendKeys(value); }
    protected String text(By by){ return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).getText(); }
    protected boolean isPresent(By by){ return !driver.findElements(by).isEmpty(); }
}
