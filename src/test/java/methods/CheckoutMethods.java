package methods;

import contexts.UiContext;
import org.testng.Assert;

public class CheckoutMethods {
    public void assertOnCheckoutInfoPage(UiContext context) {
        Assert.assertEquals(context.checkoutPage().waitUntilInfoLoaded().title(), "Checkout: Your Information");
    }

    public void fillCheckoutInfo(UiContext context, String firstName, String lastName, String postalCode) {
        context.checkoutPage().customer(firstName, lastName, postalCode);
    }

    public void assertOnCheckoutOverviewPage(UiContext context) {
        Assert.assertEquals(context.checkoutPage().waitUntilOverviewLoaded().title(), "Checkout: Overview");
    }

    public void assertCheckoutOverviewItemCount(UiContext context, int count) {
        Assert.assertEquals(context.checkoutPage().items(count), count);
    }

    public void assertCheckoutOverviewContains(UiContext context, String itemName) {
        Assert.assertTrue(context.checkoutPage().containsItem(itemName));
    }

    public void assertCheckoutTotalContains(UiContext context, String text) {
        Assert.assertTrue(context.checkoutPage().total().contains(text));
    }

    public void finishCheckout(UiContext context) {
        context.checkoutPage().finish();
    }

    public void assertOrderConfirmation(UiContext context) {
        context.checkoutPage().waitUntilCompleteLoaded();
        Assert.assertEquals(context.checkoutPage().complete(), "Thank you for your order!");
        Assert.assertTrue(context.checkoutPage().completeTextVisible());
        Assert.assertTrue(context.checkoutPage().backHomeVisible());
    }
}
