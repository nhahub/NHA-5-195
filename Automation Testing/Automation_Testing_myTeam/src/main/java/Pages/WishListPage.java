package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WishListPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By wishListProductLink = By.cssSelector("#content table tbody td.text-start a");
    private final By removeButton = By.cssSelector("#content table tbody .btn-danger");
    private final By emptyMessage = By.cssSelector("#content p");

    public WishListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getProductName() {
        wait.until(ExpectedConditions.urlContains("account/wishlist"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(wishListProductLink)).getText();
    }

    public void removeProduct() {
        WebElement removeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(removeButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", removeBtn);
    }

    public String getEmptyMessage() {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                emptyMessage, "Your wish list is empty."));
        return driver.findElement(emptyMessage).getText();
    }
}