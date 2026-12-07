package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for OpenCart 4 Login Page (route=account/login).
 * Every locator is scoped to avoid duplicate matches with the right-hand side menu.
 */
public class LoginPage extends BasePage {

    private final int timeoutSeconds;

    // Form inputs
    private static final By EMAIL_INPUT = By.id("input-email");
    private static final By PASSWORD_INPUT = By.id("input-password");

    // Scoped inside the login form for TutorialsNinja (OpenCart 3) so it never clashes with #column-right
    private static final By LOGIN_BUTTON = By.cssSelector("input[type='submit'][value='Login']");
    private static final By FORGOTTEN_PASSWORD_LINK = By.cssSelector("form[action*='account/login'] a[href*='account/forgotten']");

    // New Customer section
    private static final By CONTINUE_REGISTER_BUTTON = By.cssSelector("#content a.btn.btn-primary[href*='account/register']");

    // Breadcrumb & Header
    private static final By BREADCRUMB_HOME_ICON = By.cssSelector("ul.breadcrumb a[href*='common/home']");

    // OpenCart 3 warning banner
    private static final By WARNING_ALERT = By.cssSelector(".alert.alert-danger");

    public LoginPage(WebDriver driver, int timeoutSeconds) {
        super(driver, timeoutSeconds);
        this.timeoutSeconds = timeoutSeconds;
    }

    public LoginPage enterEmail(String email) {
        type(EMAIL_INPUT, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD_INPUT, password);
        return this;
    }

    public void clickLogin() {
        click(LOGIN_BUTTON);
    }

    public void submitWithEnterInPassword() {
        waitForVisible(PASSWORD_INPUT).sendKeys(Keys.ENTER);
    }

    public AccountPage loginAs(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
        return new AccountPage(driver, timeoutSeconds);
    }

    public void clickContinueToRegister() {
        click(CONTINUE_REGISTER_BUTTON);
    }

    public void clickForgottenPassword() {
        click(FORGOTTEN_PASSWORD_LINK);
    }

    public void clickBreadcrumbHome() {
        click(BREADCRUMB_HOME_ICON);
    }

    public boolean isPasswordMasked() {
        return "password".equalsIgnoreCase(getAttribute(PASSWORD_INPUT, "type"));
    }

    public boolean isWarningDisplayed() {
        return isDisplayed(WARNING_ALERT);
    }

    public String getWarningText() {
        return getText(WARNING_ALERT);
    }
}
