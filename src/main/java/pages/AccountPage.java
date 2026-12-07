package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for OpenCart 4 My Account Page (route=account/account).
 */
public class AccountPage extends BasePage {

    private static final By MY_ACCOUNT_HEADING = By.xpath("//div[@id='content']//h2[normalize-space()='My Account']");
    private static final By SIDE_LOGOUT_LINK = By.cssSelector("#column-right a[href*='account/logout']");

    public AccountPage(WebDriver driver, int timeoutSeconds) {
        super(driver, timeoutSeconds);
    }

    public boolean isLoaded() {
        return isDisplayed(MY_ACCOUNT_HEADING) && isDisplayed(SIDE_LOGOUT_LINK);
    }

    public void logout() {
        click(SIDE_LOGOUT_LINK);
    }
}
