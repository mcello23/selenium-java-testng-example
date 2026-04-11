package methods;

import contexts.UiContext;
import org.testng.Assert;

public class AuthMethods {
    public void login(UiContext context, String username, String password) {
        context.loginPage().submit(username, password);
    }

    public void login(UiContext context, String username) {
        login(context, username, context.users().password());
    }

    public void loginAsStandardUser(UiContext context) {
        login(context, context.users().standard());
    }

    public void assertOnProductsPage(UiContext context) {
        Assert.assertEquals(context.productsPage().title(), "Products");
    }

    public void assertLoginError(UiContext context, String message) {
        Assert.assertTrue(context.loginPage().errorMessage().contains(message));
    }

    public void assertLoginPageLoaded(UiContext context) {
        Assert.assertTrue(context.loginPage().isLoaded());
    }
}
