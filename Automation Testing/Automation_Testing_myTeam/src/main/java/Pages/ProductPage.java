package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstProductLink = By.cssSelector(".product-thumb h4 a");
    private final By addToCartButton = By.id("button-cart");
    private final By successAlert = By.cssSelector("#alert .alert-success");
    private final By cartTopLink = By.cssSelector("#top a[href*='checkout/cart']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openFirstProduct() {
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", product);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", product);
    }

    public void addToCart() {
        WebElement addBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", addBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);
    }

    public String getSuccessAlertText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successAlert)).getText();
    }

    public void goToCartPage() {
        WebElement cartLink = wait.until(ExpectedConditions.presenceOfElementLocated(cartTopLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartLink);
    }
    private final By addToWishListButton = By.cssSelector(
            "#content button[formaction*='wishlist.add'], #content button[data-bs-original-title*='Wish List']");
    private final By wishListTopLink = By.cssSelector("#top a[href*='account/wishlist']");

    public void addToWishList() {
        WebElement wishBtn = wait.until(ExpectedConditions.presenceOfElementLocated(addToWishListButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", wishBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", wishBtn);
    }

    public void goToWishListPage() {
        WebElement wishLink = wait.until(ExpectedConditions.presenceOfElementLocated(wishListTopLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", wishLink);
    }
}