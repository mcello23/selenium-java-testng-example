package pages;
import org.openqa.selenium.*;
public class ProductsPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpack = By.id("remove-sauce-labs-backpack");
    private final By addOnesie = By.id("add-to-cart-sauce-labs-onesie");
    private final By removeOnesie = By.id("remove-sauce-labs-onesie");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cart = By.cssSelector(".shopping_cart_link");
    private final By menu = By.id("react-burger-menu-btn");
    private final By reset = By.id("reset_sidebar_link");
    private final By logout = By.id("logout_sidebar_link");
    public ProductsPage(WebDriver driver){ super(driver); }
    private ProductsPage addItem(By addButton, By removeButton, String expectedBadgeCount){
        jsClick(addButton);
        waitUntilVisible(removeButton);
        cartBadge(expectedBadgeCount);
        return this;
    }
    public String title(){ return text(title); }
    public ProductsPage addBackpack(){ return addItem(addBackpack, removeBackpack, "1"); }
    public ProductsPage addTwoItems(){ addItem(addBackpack, removeBackpack, "1"); return addItem(addOnesie, removeOnesie, "2"); }
    public String cartBadge(){ return text(cartBadge); }
    public String cartBadge(String expected){ return text(cartBadge, expected); }
    public boolean hasCartBadge(){ return isPresent(cartBadge); }
    public void waitForCartBadgeToClear(){ waitUntilGone(cartBadge); }
    public CartPage cart(){ jsClick(cart); return new CartPage(driver).waitUntilLoaded(); }
    public ProductsPage resetAppState(){
        jsClick(menu);
        waitUntilVisible(reset);
        jsClick(reset);
        waitForCartBadgeToClear();
        return this;
    }
    public LoginPage logout(){ jsClick(menu); jsClick(logout); return new LoginPage(driver); }
}
