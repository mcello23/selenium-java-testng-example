package tests;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginMatrixTest extends BaseUiTest {

    @DataProvider
    public Object[][] validUsers(){
        return new Object[][]{{"standard_user"},{"problem_user"},{"performance_glitch_user"},{"error_user"},{"visual_user"}};
    }

    @Test(dataProvider = "validUsers")
    public void acceptedUsersCanLogin(String user){
        authMethods.login(context, user);
        authMethods.assertOnProductsPage(context);
        inventoryMethods.addBackpack(context);
        inventoryMethods.assertCartBadge(context, "1");
    }

    @Test
    public void lockedOutUserGetsBusinessError(){
        authMethods.login(context, context.users().locked());
        authMethods.assertLoginError(context, "locked out");
    }

    @Test
    public void wrongPasswordGetsValidationError(){
        authMethods.login(context, context.users().standard(), "wrong_secret");
        authMethods.assertLoginError(context, "do not match");
    }
}
