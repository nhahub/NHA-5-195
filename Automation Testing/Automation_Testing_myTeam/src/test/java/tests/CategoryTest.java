package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.CategoryPage;

public class CategoryTest extends BaseTest {

    @Test
    public void verifyLaptopsCategoryAndSorting() {
        CategoryPage categoryPage = new CategoryPage(driver);
        categoryPage.openLaptopsCategory();

        Assert.assertEquals(categoryPage.getCategoryHeading(), "Laptops & Notebooks",
                "Category heading did not match.");
        Assert.assertTrue(categoryPage.getProductCount() > 0,
                "No products were displayed in Laptops & Notebooks.");

        categoryPage.sortByPriceLowToHigh();
        Assert.assertTrue(driver.getCurrentUrl().contains("sort=p.price&order=ASC"),
                "URL did not update after sorting by price low to high.");
    }
}