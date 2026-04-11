package pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected BasePage(WebDriver driver){ this.driver = driver; this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); }
    protected void click(By by){ wait.until(ExpectedConditions.elementToBeClickable(by)).click(); }
    protected void jsClick(By by){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
    protected void type(By by, String value){ WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(by)); e.clear(); e.sendKeys(value); }
    protected String text(By by){ return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).getText(); }
    protected String text(By by, String expected){
        wait.until(ExpectedConditions.textToBe(by, expected));
        return text(by);
    }
    protected int count(By by){ return driver.findElements(by).size(); }
    protected int countWhen(By by, int expected){
        return wait.until(d -> {
            int size = d.findElements(by).size();
            return size == expected ? size : null;
        });
    }
    protected boolean isPresent(By by){ return !driver.findElements(by).isEmpty(); }
    protected void waitUntilVisible(By by){ wait.until(ExpectedConditions.visibilityOfElementLocated(by)); }
    protected void waitUntilGone(By by){ wait.until(ExpectedConditions.numberOfElementsToBe(by, 0)); }
    protected void waitUntilUrlContains(String fragment){ wait.until(ExpectedConditions.urlContains(fragment)); }
}
