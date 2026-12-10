package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartProductLink = By.cssSelector("#shopping-cart table tbody td.text-start a");
    private final By removeButton = By.cssSelector("#shopping-cart .btn-danger");
    private final By emptyCartMessage = By.cssSelector("#content p");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getProductName() {
        wait.until(ExpectedConditions.urlContains("checkout/cart"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartProductLink)).getText();
    }

    public void removeProduct() {
        WebElement removeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(removeButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", removeBtn);
    }

    public String getEmptyCartMessage() {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(
                emptyCartMessage, "Your shopping cart is empty!"))
                ? driver.findElement(emptyCartMessage).getText()
                : "";
    }
}