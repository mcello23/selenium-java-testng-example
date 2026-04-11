package methods;

import contexts.UiContext;
import org.testng.Assert;

public class CartMethods {
    public void assertOnCartPage(UiContext context) {
        Assert.assertEquals(context.cartPage().waitUntilLoaded().title(), "Your Cart");
    }

    public void assertCartItemCount(UiContext context, int count) {
        Assert.assertEquals(context.cartPage().items(count), count);
    }

    public void assertCartContains(UiContext context, String itemName) {
        Assert.assertTrue(context.cartPage().containsItem(itemName));
    }

    public void proceedToCheckout(UiContext context) {
        context.cartPage().checkout();
    }
}
