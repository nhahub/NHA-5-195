package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.RegisterPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.goToRegisterPage();

        String email = "login" + System.currentTimeMillis() + "@mail.com";
        String password = "Test@1234";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerNewAccount("Ahmed", "Ali", email, password);
        registerPage.getSuccessHeading();

        homePage.logout();
        homePage.goToLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        Assert.assertEquals(loginPage.getAccountHeading(), "My Account",
                "User was not redirected to My Account page.");
    }

    @Test
    public void verifyInvalidLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong" + System.currentTimeMillis() + "@mail.com", "WrongPass123");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Warning: No match for E-Mail Address and/or Password."),
                "Expected login error message did not appear.");
    }
}