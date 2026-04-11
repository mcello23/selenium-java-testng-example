package pages;
import org.openqa.selenium.*;
public class CheckoutPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By first = By.id("first-name");
    private final By last = By.id("last-name");
    private final By zip = By.id("postal-code");
    private final By cont = By.id("continue");
    private final By finish = By.id("finish");
    private final By items = By.cssSelector(".cart_item");
    private final By total = By.cssSelector("div.summary_total_label");
    private final By complete = By.cssSelector("h2.complete-header");
    private final By completeText = By.cssSelector("div.complete-text");
    private final By backHome = By.id("back-to-products");
    public CheckoutPage(WebDriver driver){ super(driver); }
    private void fillInput(By by, String value){
        type(by, value);
        WebElement input = driver.findElement(by);
        ((JavascriptExecutor) driver).executeScript(
                "const input = arguments[0];" +
                "const value = arguments[1];" +
                "const descriptor = Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value');" +
                "descriptor.set.call(input, value);" +
                "input.dispatchEvent(new Event('input', { bubbles: true }));" +
                "input.dispatchEvent(new Event('change', { bubbles: true }));",
                input,
                value
        );
    }
    public CheckoutPage waitUntilInfoLoaded(){ waitUntilUrlContains("checkout-step-one.html"); text(title, "Checkout: Your Information"); return this; }
    public CheckoutPage waitUntilOverviewLoaded(){ waitUntilUrlContains("checkout-step-two.html"); text(title, "Checkout: Overview"); return this; }
    public CheckoutPage waitUntilCompleteLoaded(){ waitUntilUrlContains("checkout-complete.html"); text(complete, "Thank you for your order!"); return this; }
    public String title(){ return text(title); }
    public CheckoutPage customer(String f,String l,String z){ fillInput(first,f); fillInput(last,l); fillInput(zip,z); jsClick(cont); return waitUntilOverviewLoaded(); }
    public int items(){ return count(items); }
    public int items(int expected){ return countWhen(items, expected); }
    public boolean containsItem(String itemName){
        return !driver.findElements(By.xpath("//div[@class='inventory_item_name' and normalize-space()='" + itemName + "']")).isEmpty();
    }
    public String total(){ return text(total); }
    public CheckoutPage finish(){ jsClick(finish); return waitUntilCompleteLoaded(); }
    public String complete(){ return text(complete); }
    public boolean completeTextVisible(){ return isPresent(completeText); }
    public boolean backHomeVisible(){ return isPresent(backHome); }
}
