package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.AccountPage;
import Pages.HomePage;
import Pages.RegisterPage;

public class AccountTest extends BaseTest {

    @Test
    public void verifyUpdateAccountDetails() {
        HomePage homePage = new HomePage(driver);
        homePage.goToRegisterPage();

        String email = "acc" + System.currentTimeMillis() + "@mail.com";
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerNewAccount("Ahmed", "Ali", email, "Test@1234");
        registerPage.getSuccessHeading();

        homePage.goToMyAccountPage();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.openEditAccount();
        accountPage.updateName("Mohamed", "Hassan");

        String alert = accountPage.getSuccessAlertText();
        Assert.assertTrue(alert.contains("Success: Your account has been successfully updated."),
                "Account update success alert did not appear.");
    }
}