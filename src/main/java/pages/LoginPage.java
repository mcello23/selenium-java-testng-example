package pages;
import org.openqa.selenium.*;
import utils.Config;
public class LoginPage extends BasePage {
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By login = By.id("login-button");
    private final By error = By.cssSelector("h3[data-test='error']");
    public LoginPage(WebDriver driver){ super(driver); }
    public LoginPage open(){ driver.get(Config.BASE_URL); return this; }
    public LoginPage submit(String user, String pass){ type(username,user); type(password,pass); click(login); return this; }
    public ProductsPage loginValid(String user){ submit(user, Config.PASSWORD); return new ProductsPage(driver); }
    public String errorMessage(){ return text(error); }
    public boolean isLoaded(){ return isPresent(username) && isPresent(password) && isPresent(login); }
}
