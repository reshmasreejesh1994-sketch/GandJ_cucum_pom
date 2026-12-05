package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CartCheckoutPage;
import pages.CommonPage;

public class CartCheckoutSteps {

    CommonPage commonPage = new CommonPage(Hooks.driver);
    CartCheckoutPage cartCheckoutPage = new CartCheckoutPage(Hooks.driver);

    @Given("the user navigates to the Cart page")
    public void navigateToCartPage() {
        commonPage.clickHeaderMenu("Cart");
    }

    @Then("the Cart page should display {string}")
    public void verifyProductInCart(String productName) {
        Assert.assertTrue("Product '" + productName + "' was not found in the cart",
                cartCheckoutPage.isProductDisplayedInCart(productName));
    }

    @Then("the Cart page should display quantity {string}")
    public void verifyQuantityInCart(String expectedQty) {
        Assert.assertTrue("Expected quantity '" + expectedQty + "' was not found in the cart",
                cartCheckoutPage.isQuantityDisplayedInCart(expectedQty));
    }

    @When("the user applies coupon code {string}")
    public void applyCouponCode(String coupon) {
        cartCheckoutPage.applyCoupon(coupon);
    }

    @Then("coupon feedback should be displayed")
    public void verifyCouponFeedback() {
        Assert.assertTrue("Coupon feedback message was not displayed",
                cartCheckoutPage.isCouponFeedbackDisplayed());
    }

    @When("the user clicks Place Order")
    public void clickPlaceOrder() {
        cartCheckoutPage.clickPlaceOrder();
    }

    @Then("the checkout or login confirmation should be displayed")
    public void verifyCheckoutOrLoginConfirmation() {
        Assert.assertTrue("Neither order confirmation nor login prompt appeared",
                cartCheckoutPage.isCheckoutOrLoginConfirmationDisplayed());
    }

    @Then("the order confirmation should be displayed")
    public void verifyOrderConfirmation() {
        Assert.assertTrue("Order confirmation message was not displayed",
                cartCheckoutPage.isOrderConfirmationDisplayed());
    }

    @When("the user removes the item from the cart")
    public void removeItemFromCart() {
        cartCheckoutPage.removeFirstItem();
    }

    @Then("the shopping cart should be empty")
    public void verifyCartIsEmpty() {
        Assert.assertTrue("Expected shopping cart to be empty",
                cartCheckoutPage.isCartEmpty());
    }
    
    @Then("the Place Order button should not be displayed")
    public void verifyPlaceOrderNotDisplayed() {
        Assert.assertFalse("Expected Place Order button to be hidden on an empty cart",
                cartCheckoutPage.isPlaceOrderButtonDisplayed());
    }

    @Then("the coupon input and Apply button should be displayed")
    public void verifyCouponControlsDisplayed() {
        Assert.assertTrue("Coupon input or Apply button is missing on Cart page",
                cartCheckoutPage.areCouponControlsDisplayed());
    }

    @When("the user clicks the product link {string} in the cart")
    public void clickProductLinkInCart(String productName) {
        cartCheckoutPage.clickProductTitleInCart(productName);
    }

}
