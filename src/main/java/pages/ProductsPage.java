package pages;
import org.openqa.selenium.*;
public class ProductsPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By addOnesie = By.id("add-to-cart-sauce-labs-onesie");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cart = By.cssSelector(".shopping_cart_link");
    private final By menu = By.id("react-burger-menu-btn");
    private final By reset = By.id("reset_sidebar_link");
    private final By logout = By.id("logout_sidebar_link");
    public ProductsPage(WebDriver driver){ super(driver); }
    public String title(){ return text(title); }
    public ProductsPage addBackpack(){ click(addBackpack); return this; }
    public ProductsPage addTwoItems(){ click(addBackpack); click(addOnesie); return this; }
    public String cartBadge(){ return text(cartBadge); }
    public boolean hasCartBadge(){ return isPresent(cartBadge); }
    public CartPage cart(){ click(cart); return new CartPage(driver); }
    public ProductsPage resetAppState(){ click(menu); click(reset); return this; }
    public LoginPage logout(){ click(menu); click(logout); return new LoginPage(driver); }
}
