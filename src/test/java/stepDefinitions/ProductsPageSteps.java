package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CommonPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class ProductsPageSteps {

    CommonPage commonPage = new CommonPage(Hooks.driver);
    ProductsPage productsPage = new ProductsPage(Hooks.driver);
    ProductDetailsPage productDetailsPage = new ProductDetailsPage(Hooks.driver);

    @Given("the user navigates to the Products page")
    public void navigateToProductsPage() {
        commonPage.clickHeaderMenu("Products");
    }

    @Then("the catalog should display product cards with titles and prices")
    public void verifyCatalogCardsComplete() {
        Assert.assertTrue("Product cards, titles, or prices are missing",
                productsPage.areProductCardsComplete());
    }

    @When("the user filters products by category {string}")
    public void filterByCategory(String category) {
        productsPage.selectCategory(category);
    }

    @Then("matching products should be displayed in the catalog")
    public void verifyMatchingProductsDisplayed() {
        Assert.assertTrue("Expected at least 1 product in catalog but found 0",
                productsPage.getDisplayedProductCount() > 0);
    }

    @When("the user searches for product {string}")
    public void searchForProduct(String keyword) {
        productsPage.searchProduct(keyword);
    }

    @Then("no products should be displayed in the catalog")
    public void verifyNoProductsDisplayed() {
        Assert.assertEquals("Expected 0 products for invalid search",
                0, productsPage.getDisplayedProductCount());
    }

    @When("the user opens the product {string}")
    public void openProduct(String productName) {
        productsPage.openProductByName(productName);
    }

    @When("the user opens the first product in the catalog")
    public void openFirstProduct() {
        productsPage.openFirstAvailableProduct();
    }

    @Then("all product details elements should be visible on the product page")
    public void verifyAllProductDetailsVisible() {
        Assert.assertTrue("One or more product details elements are missing",
                productDetailsPage.areAllProductDetailsDisplayed());
    }

    @When("the user checks stock availability for store {string}")
    public void checkStockForStore(String storeName) {
        productDetailsPage.checkStockForStore(storeName);
    }

    @Then("stock availability units should be displayed")
    public void verifyStockUnitsDisplayed() {
        String stockText = productDetailsPage.getStockCheckResult();
        Assert.assertTrue("Expected stock units text but got: " + stockText,
                stockText != null && stockText.toLowerCase().contains("units"));
    }

    @When("the user selects quantity {string}")
    public void selectQuantityOnly(String qty) {
        productDetailsPage.selectQuantity(qty);
    }

    @Then("the selected quantity should be {string}")
    public void verifySelectedQuantity(String expectedQty) {
        Assert.assertEquals(expectedQty, productDetailsPage.getSelectedQuantity());
    }

    @When("the user selects quantity {string} and clicks Add to Cart")
    public void selectQuantityAndAddToCart(String qty) {
        productDetailsPage.selectQuantity(qty);
        productDetailsPage.clickAddToCart();
    }

    @When("the user clicks Return to list")
    public void clickReturnToList() {
        productDetailsPage.clickReturnToList();
    }
    @Then("the product details image should load properly")
    public void verifyProductDetailsImageLoaded() {
        Assert.assertTrue("Product details image failed to load (naturalWidth = 0)",
                productDetailsPage.isProductImageLoaded());
    }

    @When("the user selects the maximum available quantity")
    public void selectMaximumAvailableQuantity() {
        String maxQty = productDetailsPage.selectMaxAvailableQuantity();
        Assert.assertEquals("Dropdown did not reflect the maximum quantity",
                maxQty, productDetailsPage.getSelectedQuantity());
    }

    
    @Then("the store location dropdown and Check Stock button should be displayed")
    public void verifyStockControlsDisplayed() {
        Assert.assertTrue("Store location dropdown or Check Stock button is missing",
                productDetailsPage.areStockCheckControlsDisplayed());
    }

    @Then("the store location dropdown should contain {string}, {string}, and {string}")
    public void verifyStoreDropdownOptions(String store1, String store2, String store3) {
        java.util.List<String> availableStores = productDetailsPage.getAvailableStoreLocations();
        Assert.assertTrue("Missing store: " + store1 + " in " + availableStores, availableStores.contains(store1));
        Assert.assertTrue("Missing store: " + store2 + " in " + availableStores, availableStores.contains(store2));
        Assert.assertTrue("Missing store: " + store3 + " in " + availableStores, availableStores.contains(store3));
    }

    @Then("the selected store location should be {string}")
    public void verifySelectedStoreLocation(String expectedStore) {
        Assert.assertEquals(expectedStore, productDetailsPage.getSelectedStoreLocation());
    }

    @Then("stock availability units should be displayed in valid numeric format")
    public void verifyStockUnitsNumericFormat() {
        String stockText = productDetailsPage.getStockCheckResult();
        Assert.assertTrue("Expected numeric stock units (e.g., '140 units') but got: " + stockText,
                stockText != null && stockText.trim().matches("\\d+\\s+units"));
    }

}
