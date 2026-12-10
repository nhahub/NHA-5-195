package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test
    public void verifyValidRegistration() {
        HomePage homePage = new HomePage(driver);
        homePage.goToRegisterPage();

        String uniqueEmail = "user" + System.currentTimeMillis() + "@mail.com";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerNewAccount("Ahmed", "Ali", uniqueEmail, "Test@1234");

        String actualHeading = registerPage.getSuccessHeading();
        Assert.assertEquals(actualHeading, "Your Account Has Been Created!",
                "Account registration success message did not appear.");
    }
}