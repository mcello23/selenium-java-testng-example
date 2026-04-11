package methods;

import contexts.UiContext;
import org.testng.Assert;

public class InventoryMethods {
    public void addBackpack(UiContext context) {
        context.productsPage().addBackpack();
    }

    public void addTwoItems(UiContext context) {
        context.productsPage().addTwoItems();
    }

    public void openCart(UiContext context) {
        context.productsPage().cart();
    }

    public void resetAppState(UiContext context) {
        context.productsPage().resetAppState();
    }

    public void assertCartBadge(UiContext context, String count) {
        Assert.assertTrue(context.productsPage().hasCartBadge());
        Assert.assertEquals(context.productsPage().cartBadge(count), count);
    }

    public void assertCartBadgeCleared(UiContext context) {
        context.productsPage().waitForCartBadgeToClear();
        Assert.assertFalse(context.productsPage().hasCartBadge());
    }
}
