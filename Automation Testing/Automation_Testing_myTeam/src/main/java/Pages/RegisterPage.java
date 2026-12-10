package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstNameInput = By.id("input-firstname");
    private final By lastNameInput = By.id("input-lastname");
    private final By emailInput = By.id("input-email");
    private final By passwordInput = By.id("input-password");
    private final By privacyCheckbox = By.cssSelector("input[name='agree']");
    private final By continueButton = By.cssSelector("#form-register button[type='submit']");
    private final By successHeading = By.cssSelector("#content h1");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void registerNewAccount(String firstName, String lastName, String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);

        WebElement agreeBox = driver.findElement(privacyCheckbox);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", agreeBox);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", agreeBox);

        WebElement submitBtn = driver.findElement(continueButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);

    }

    public String getSuccessHeading() {
        wait.until(ExpectedConditions.urlContains("account/success"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successHeading)).getText();
    }
}