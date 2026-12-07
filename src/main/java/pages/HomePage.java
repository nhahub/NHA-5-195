package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for OpenCart 4 header and home navigation actions.
 */
public class HomePage extends BasePage {

    // Unique header locators for TutorialsNinja (OpenCart 3)
    private static final By MY_ACCOUNT_DROPDOWN = By.cssSelector("#top-links a.dropdown-toggle[title='My Account']");
    private static final By LOGIN_MENU_LINK = By.cssSelector("#top-links ul.dropdown-menu a[href*='account/login']");
    private static final By SEARCH_INPUT = By.cssSelector("#search input[name='search']");
    private static final By SEARCH_BUTTON = By.cssSelector("#search button[type='button']");

    public HomePage(WebDriver driver, int timeoutSeconds) {
        super(driver, timeoutSeconds);
    }

    public LoginPage navigateToLoginViaHeader() {
        click(MY_ACCOUNT_DROPDOWN);
        click(LOGIN_MENU_LINK);
        return new LoginPage(driver, 10);
    }

    public void searchFor(String keyword) {
        type(SEARCH_INPUT, keyword);
        click(SEARCH_BUTTON);
    }

    public boolean isSearchBoxDisplayed() {
        return isDisplayed(SEARCH_INPUT);
    }
}
