package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CategoryPage;
import pages.ProductPage;

public class GetirTest extends BaseTest {

    @Test
    public void fitForm_Granola_LowestPrice_ShouldMatchOnDetail() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLoaded(), "Home not loaded");

        home.clickFitForm();

        CategoryPage category = new CategoryPage(driver);
        Assert.assertTrue(category.isLoaded(), "Fit&Form page not loaded");
        Assert.assertTrue(category.isCartEmpty(), "Basket is not empty!");

        category.clickGranola();
        String listPrice = category.openLowestPricedProductAndReturnListPrice();

        ProductPage product = new ProductPage(driver);
        Assert.assertTrue(product.isLoaded(), "Product detail not loaded");
        String detailPrice = product.getProductPriceNormalized();

        Assert.assertEquals(detailPrice, listPrice, "Category vs Detail price mismatch");
    }
}
