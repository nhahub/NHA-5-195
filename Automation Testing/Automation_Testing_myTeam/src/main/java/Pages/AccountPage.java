package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By editAccountLink = By.cssSelector("#content a[href*='account/edit']");
    private final By firstNameInput = By.id("input-firstname");
    private final By lastNameInput = By.id("input-lastname");
    private final By continueButton = By.cssSelector("#content form button[type='submit']");
    private final By successAlert = By.cssSelector("#alert .alert-success, .alert-success");
    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openEditAccount() {
        wait.until(ExpectedConditions.urlContains("account/account"));
        WebElement editLink = wait.until(ExpectedConditions.elementToBeClickable(editAccountLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", editLink);
        wait.until(ExpectedConditions.urlContains("account/edit"));
    }

    public void updateName(String newFirstName, String newLastName) {
        WebElement first = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        first.clear();
        first.sendKeys(newFirstName);

        WebElement last = driver.findElement(lastNameInput);
        last.clear();
        last.sendKeys(newLastName);

        WebElement submitBtn = driver.findElement(continueButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", submitBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
    }

    public String getSuccessAlertText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successAlert)).getText();
    }
}