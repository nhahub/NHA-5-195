package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By checkoutTopLink = By.cssSelector("#top a[href*='checkout/checkout']");
    private final By guestRadio = By.id("input-guest");
    private final By firstNameInput = By.id("input-firstname");
    private final By lastNameInput = By.id("input-lastname");
    private final By emailInput = By.id("input-email");
    private final By addressInput = By.id("input-shipping-address-1");
    private final By cityInput = By.id("input-shipping-city");
    private final By postcodeInput = By.id("input-shipping-postcode");
    private final By countrySelect = By.id("input-shipping-country");
    private final By zoneSelect = By.id("input-shipping-zone");
    private final By continueButton = By.id("button-register");

    private final By chooseShippingMethodBtn = By.id("button-shipping-methods");
    private final By firstShippingRadio = By.cssSelector("#modal-shipping input[name='shipping_method']");
    private final By confirmShippingMethodBtn = By.id("button-shipping-method");

    private final By choosePaymentMethodBtn = By.id("button-payment-methods");
    private final By firstPaymentRadio = By.cssSelector("#modal-payment input[type='radio']");
    private final By confirmPaymentMethodBtn = By.id("button-payment-method");

    private final By confirmOrderButton = By.id("button-confirm");
    private final By orderSuccessHeading = By.cssSelector("#content h1");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void jsClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void goToCheckoutPage() {
        jsClick(checkoutTopLink);
        wait.until(ExpectedConditions.urlContains("checkout/checkout"));
    }

    public void fillGuestCheckoutDetails(String firstName, String lastName, String email,
                                         String address, String city, String postcode) {
        jsClick(guestRadio);
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(postcodeInput).sendKeys(postcode);

        Select country = new Select(driver.findElement(countrySelect));
        country.selectByVisibleText("United Kingdom");

        wait.until(d -> new Select(d.findElement(zoneSelect)).getOptions().size() > 1);
        Select zone = new Select(driver.findElement(zoneSelect));
        zone.selectByIndex(1);

        jsClick(continueButton);
        jsClick(continueButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#alert .alert-success")));
    }

    public void selectShippingMethodIfPresent() {
        if (!driver.findElements(chooseShippingMethodBtn).isEmpty()) {
            jsClick(chooseShippingMethodBtn);
            wait.until(ExpectedConditions.visibilityOfElementLocated(firstShippingRadio));
            jsClick(firstShippingRadio);
            jsClick(confirmShippingMethodBtn);
        }
    }

    public void selectPaymentMethod() {
        wait.until(ExpectedConditions.elementToBeClickable(choosePaymentMethodBtn));
        jsClick(choosePaymentMethodBtn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstPaymentRadio));
        jsClick(firstPaymentRadio);
        jsClick(confirmPaymentMethodBtn);
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));
        jsClick(confirmOrderButton);
    }

    public String getOrderSuccessHeading() {
        wait.until(ExpectedConditions.urlContains("checkout/success"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessHeading)).getText();
    }
    public String getGuestSuccessAlert() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#alert .alert-success"))).getText();
    }
}