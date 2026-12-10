package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CategoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By laptopsSeeAllLink = By.cssSelector("a.see-all[href*='path=18']");
    private final By categoryHeading = By.cssSelector("#content h1, #content h2");
    private final By productCards = By.cssSelector(".product-thumb");
    private final By sortDropdown = By.id("input-sort");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openLaptopsCategory() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(laptopsSeeAllLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("path=18"));
    }

    public String getCategoryHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(categoryHeading)).getText();
    }

    public int getProductCount() {
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCards));
        return products.size();
    }

    public void sortByPriceLowToHigh() {
        WebElement selectEl = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(selectEl).selectByVisibleText("Price (Low > High)");
        wait.until(ExpectedConditions.urlContains("order=ASC"));
    }
}