package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Thread-safe BaseTest managing WebDriver lifecycle for each test method.
 */
public abstract class baseTest {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    protected int timeoutSeconds;
    protected String loginUrl;
    protected String validEmail;
    protected String validPassword;

    protected WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        timeoutSeconds = ConfigReader.getInt("timeoutSeconds");
        loginUrl = ConfigReader.get("loginUrl");
        validEmail = ConfigReader.get("validEmail");
        validPassword = ConfigReader.get("validPassword");

        ChromeOptions options = new ChromeOptions();
        if (ConfigReader.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        DRIVER.set(driver);

        driver.get(loginUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
