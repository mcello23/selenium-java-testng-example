package tests;
import org.testng.annotations.Test;

public class E2ECommerceTest extends BaseUiTest {

    @Test
    public void userCanBuyTwoItemsAndSeeOrderConfirmation(){
        authMethods.loginAsStandardUser(context);
        inventoryMethods.addTwoItems(context);
        inventoryMethods.openCart(context);
        cartMethods.assertOnCartPage(context);
        cartMethods.assertCartItemCount(context, 2);
        cartMethods.assertCartContains(context, "Sauce Labs Backpack");
        cartMethods.assertCartContains(context, "Sauce Labs Onesie");
        cartMethods.proceedToCheckout(context);
        checkoutMethods.assertOnCheckoutInfoPage(context);
        checkoutMethods.fillCheckoutInfo(context, "Marcelo", "Costa", "28001");
        checkoutMethods.assertOnCheckoutOverviewPage(context);
        checkoutMethods.assertCheckoutOverviewItemCount(context, 2);
        checkoutMethods.assertCheckoutOverviewContains(context, "Sauce Labs Backpack");
        checkoutMethods.assertCheckoutOverviewContains(context, "Sauce Labs Onesie");
        checkoutMethods.assertCheckoutTotalContains(context, "Total");
        checkoutMethods.finishCheckout(context);
        checkoutMethods.assertOrderConfirmation(context);
    }

    @Test
    public void cartBadgeAndCartCountStayConsistent(){
        authMethods.loginAsStandardUser(context);
        inventoryMethods.addTwoItems(context);
        inventoryMethods.assertCartBadge(context, "2");
        inventoryMethods.openCart(context);
        cartMethods.assertCartItemCount(context, 2);
    }

    @Test
    public void resetAppStateClearsCartBadge(){
        authMethods.loginAsStandardUser(context);
        inventoryMethods.addTwoItems(context);
        inventoryMethods.assertCartBadge(context, "2");
        inventoryMethods.resetAppState(context);
        inventoryMethods.assertCartBadgeCleared(context);
    }
}
