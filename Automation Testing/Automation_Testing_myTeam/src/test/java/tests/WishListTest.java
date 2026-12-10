package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.ProductPage;
import Pages.RegisterPage;
import Pages.WishListPage;

public class WishListTest extends BaseTest {

    @Test
    public void verifyAddAndRemoveFromWishList() {
        HomePage homePage = new HomePage(driver);
        homePage.goToRegisterPage();

        String email = "wish" + System.currentTimeMillis() + "@mail.com";
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerNewAccount("Ahmed", "Ali", email, "Test@1234");
        registerPage.getSuccessHeading();

        homePage.searchFor("MacBook");

        ProductPage productPage = new ProductPage(driver);
        productPage.openFirstProduct();
        productPage.addToWishList();

        String alert = productPage.getSuccessAlertText();
        Assert.assertTrue(alert.contains("wish list"),
                "Add to wish list success alert did not appear.");

        productPage.goToWishListPage();

        WishListPage wishListPage = new WishListPage(driver);
        Assert.assertTrue(wishListPage.getProductName().contains("MacBook"),
                "MacBook was not found in wish list.");

        wishListPage.removeProduct();
        Assert.assertTrue(wishListPage.getEmptyMessage().contains("Your wish list is empty."),
                "Wish list was not emptied after removing the product.");
    }
}