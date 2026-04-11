package pages;
import org.openqa.selenium.*;
public class CartPage extends BasePage {
    private final By items = By.cssSelector(".cart_item");
    private final By title = By.cssSelector("span.title");
    private final By checkout = By.id("checkout");
    public CartPage(WebDriver driver){ super(driver); }
    public CartPage waitUntilLoaded(){ waitUntilUrlContains("cart.html"); text(title, "Your Cart"); return this; }
    public int items(){ return count(items); }
    public int items(int expected){ return countWhen(items, expected); }
    public String title(){ return text(title); }
    public boolean containsItem(String itemName){
        return !driver.findElements(By.xpath("//div[@class='inventory_item_name' and normalize-space()='" + itemName + "']")).isEmpty();
    }
    public CheckoutPage checkout(){ jsClick(checkout); return new CheckoutPage(driver).waitUntilInfoLoaded(); }
}
