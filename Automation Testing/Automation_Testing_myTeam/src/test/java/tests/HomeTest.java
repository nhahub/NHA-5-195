package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;

public class HomeTest extends BaseTest {

    @Test
    public void verifySearchProduct() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("MacBook");

        String heading = homePage.getSearchHeading();
        Assert.assertTrue(heading.contains("Search - MacBook"),
                "Search heading did not match expected text.");
    }
}