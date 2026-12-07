package tests;

import base.baseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;

/**
 * Automated test suite for OpenCart Login Page mapped to opencart-login-100-test-cases-en.xlsx.
 */
public class LoginTest extends baseTest {

    @Test(priority = 1, description = "TC-001: Valid login via Login button redirects to My Account")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        AccountPage accountPage = loginPage.loginAs(validEmail, validPassword);
        Assert.assertTrue(accountPage.isLoaded(), "My Account page should be displayed after valid login");
    }

    @Test(priority = 2, description = "TC-002: Valid login using Enter key in Password field")
    public void testValidLoginWithEnterKey() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        loginPage.enterEmail(validEmail)
                .enterPassword(validPassword)
                .submitWithEnterInPassword();
        Assert.assertTrue(new AccountPage(getDriver(), timeoutSeconds).isLoaded(),
                "Login via Enter key in password field should succeed");
    }

    @Test(priority = 3, description = "TC-004: Login with uppercase email succeeds (case-insensitive)")
    public void testUppercaseEmailLogin() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        AccountPage accountPage = loginPage.loginAs(validEmail.toUpperCase(), validPassword);
        Assert.assertTrue(accountPage.isLoaded(), "Email matching should be case-insensitive");
    }

    @Test(priority = 4, description = "TC-009: Continue button under New Customer navigates to Register")
    public void testNavigateToRegister() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        loginPage.clickContinueToRegister();
        Assert.assertTrue(getDriver().getCurrentUrl().contains("account/register"),
                "URL should navigate to account/register");
    }

    @Test(priority = 5, description = "TC-010: Forgotten Password link navigates to password recovery")
    public void testNavigateToForgottenPassword() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        loginPage.clickForgottenPassword();
        Assert.assertTrue(getDriver().getCurrentUrl().contains("account/forgotten"),
                "URL should navigate to account/forgotten");
    }

    @Test(priority = 6, description = "TC-012: Home icon in breadcrumb navigates to store homepage")
    public void testBreadcrumbHomeIcon() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        loginPage.clickBreadcrumbHome();
        Assert.assertTrue(getDriver().getCurrentUrl().contains("common/home"),
                "URL should navigate to common/home");
    }

    @Test(priority = 7, description = "TC-016: Header search from Login page navigates to search results")
    public void testHeaderSearchFromLoginPage() {
        HomePage homePage = new HomePage(getDriver(), timeoutSeconds);
        homePage.searchFor("MacBook");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("product/search"),
                "URL should navigate to product/search");
    }

    @Test(priority = 8, description = "TC-071: Password input field is masked")
    public void testPasswordFieldIsMasked() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password field must have type='password'");
    }

    @Test(priority = 9, description = "TC-026: Browser Back button after Logout must not expose My Account")
    public void testBackButtonAfterLogout() {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        AccountPage accountPage = loginPage.loginAs(validEmail, validPassword);
        Assert.assertTrue(accountPage.isLoaded(), "Login should succeed before testing logout");

        accountPage.logout();
        getDriver().navigate().back();
        Assert.assertFalse(new AccountPage(getDriver(), timeoutSeconds).isLoaded(),
                "My Account must not remain accessible via Back button after logout");
    }

    @DataProvider(name = "negativeLoginCases")
    public Object[][] negativeLoginCases() {
        return new Object[][]{
                {"TC-019", "notregistered@example.com", "WrongPass123"},
                {"TC-020", validEmail, "WrongPassword!"},
                {"TC-031", "", ""},
                {"TC-032", "", "Test@1234"},
                {"TC-033", validEmail, ""},
                {"TC-037", "invalid-email-format", "Test@1234"},
                {"TC-060", "' OR '1'='1", "' OR '1'='1"}
        };
    }

    @Test(priority = 10, dataProvider = "negativeLoginCases",
            description = "Negative, Empty Fields & Security Login Tests")
    public void testNegativeLogin(String tcId, String email, String password) {
        LoginPage loginPage = new LoginPage(getDriver(), timeoutSeconds);
        loginPage.enterEmail(email)
                .enterPassword(password)
                .clickLogin();

        Assert.assertTrue(loginPage.isWarningDisplayed() || getDriver().getCurrentUrl().contains("account/login"),
                tcId + ": Invalid login must show warning or remain on login page");
    }
}
