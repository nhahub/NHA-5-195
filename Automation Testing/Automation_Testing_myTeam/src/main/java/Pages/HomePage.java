package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators (CSS Selectors)
    private final By searchInput = By.cssSelector("input[name='search']");
    private final By searchButton = By.cssSelector("#search button");
    private final By searchHeading = By.cssSelector("#content h1");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchFor(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).clear();
        driver.findElement(searchInput).sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    public String getSearchHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchHeading)).getText();
    }
    private final By myAccountIcon = By.cssSelector("#top i.fa-user");
    private final By registerLink = By.cssSelector("#top a[href*='account/register']");

    public void goToRegisterPage() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }
    private final By loginLink = By.cssSelector("#top a[href*='account/login']");
    private final By logoutLink = By.cssSelector("#top a[href*='account/logout']");

    public void goToLoginPage() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }
    private final By myAccountLink = By.cssSelector("#top .dropdown-menu a[href*='account/account']");

    public void goToMyAccountPage() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(myAccountLink)).click();
    }
}