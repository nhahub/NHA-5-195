package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.CheckoutPage;
import Pages.HomePage;
import Pages.ProductPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyGuestCheckoutDetailsSaved() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("MacBook");

        ProductPage productPage = new ProductPage(driver);
        productPage.openFirstProduct();
        productPage.addToCart();
        productPage.getSuccessAlertText();

        String email = "guest" + System.currentTimeMillis() + "@mail.com";

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.goToCheckoutPage();
        checkoutPage.fillGuestCheckoutDetails("Ahmed", "Ali", email, "10 Downing Street", "London", "SW1A 2AA");

        String alert = checkoutPage.getGuestSuccessAlert();
        Assert.assertTrue(alert.contains("Success"),
                "Guest checkout details were not saved.");
    }
}