package tests;
import contexts.UiContext;
import io.qameta.allure.Attachment;
import methods.AuthMethods;
import methods.CartMethods;
import methods.CheckoutMethods;
import methods.InventoryMethods;
import org.openqa.selenium.*;
import org.testng.annotations.*;
import utils.DriverFactory;
public abstract class BaseUiTest {
    protected WebDriver driver;
    protected UiContext context;
    protected AuthMethods authMethods;
    protected InventoryMethods inventoryMethods;
    protected CartMethods cartMethods;
    protected CheckoutMethods checkoutMethods;
    @BeforeMethod(alwaysRun = true)
    public void setup(){
        driver = DriverFactory.create();
        context = new UiContext(driver);
        authMethods = new AuthMethods();
        inventoryMethods = new InventoryMethods();
        cartMethods = new CartMethods();
        checkoutMethods = new CheckoutMethods();
    }
    @AfterMethod(alwaysRun = true)
    public void teardown(){ screenshot(); if (driver != null) driver.quit(); }
    @Attachment(value = "Final screenshot", type = "image/png")
    public byte[] screenshot(){ return driver == null ? new byte[0] : ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES); }
}
