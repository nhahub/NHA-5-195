package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.CartPage;
import Pages.HomePage;
import Pages.ProductPage;

public class CartTest extends BaseTest {

    @Test
    public void verifyAddAndRemoveProductFromCart() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("MacBook");

        ProductPage productPage = new ProductPage(driver);
        productPage.openFirstProduct();
        productPage.addToCart();

        String alertText = productPage.getSuccessAlertText();
        Assert.assertTrue(alertText.contains("Success: You have added MacBook to your shopping cart!"),
                "Add to cart success alert did not appear.");

        productPage.goToCartPage();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.getProductName().contains("MacBook"),
                "MacBook was not found in the shopping cart.");

        cartPage.removeProduct();
        Assert.assertTrue(cartPage.getEmptyCartMessage().contains("Your shopping cart is empty!"),
                "Cart was not emptied after removing the product.");
    }
}