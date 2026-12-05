package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartCheckoutPage extends BasePage {

    private final By couponInput = By.cssSelector("input[name='coupon']");
    private final By applyCouponButton = By.xpath("//button[contains(translate(., 'APPLY', 'apply'), 'apply')]");
    private final By couponFeedback = By.xpath("//*[contains(translate(., 'COUPON', 'coupon'), 'coupon') or contains(translate(., 'DISCOUNT', 'discount'), 'discount') or contains(translate(., 'INVALID', 'invalid'), 'invalid') or contains(translate(., 'APPLIED', 'applied'), 'applied')]");
    private final By placeOrderButton = By.xpath("//button[contains(translate(., 'PLACE ORDER', 'place order'), 'place order')]");
    private final By removeItemButton = By.xpath("//button[contains(translate(., 'REMOVE', 'remove'), 'remove')] | //a[contains(translate(., 'REMOVE', 'remove'), 'remove')]");
    private final By emptyCartMessage = By.xpath("//*[contains(translate(., 'EMPTY', 'empty'), 'empty') or contains(translate(., 'NO ITEMS', 'no items'), 'no items')]");
    private final By orderConfirmationMessage = By.xpath("//*[contains(translate(., 'THANK YOU', 'thank you'), 'thank you') or contains(translate(., 'ORDER', 'order'), 'order') or contains(translate(., 'PLACED', 'placed'), 'placed')]");

    public CartCheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDisplayedInCart(String productName) {
        String lowerName = productName.toLowerCase();
        By itemLocator = By.xpath("//*[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + lowerName + "')]");
        return isDisplayed(itemLocator);
    }

    public boolean isQuantityDisplayedInCart(String expectedQty) {
        By qtyLocator = By.xpath("//*[normalize-space()='" + expectedQty + "'] | //input[@value='" + expectedQty + "']");
        return isDisplayed(qtyLocator);
    }

    public void applyCoupon(String couponCode) {
        scrollToElement(couponInput);
        enterText(couponInput, couponCode, "Coupon Code Input");
        click(applyCouponButton, "Apply Coupon Button");
    }

    public boolean isCouponFeedbackDisplayed() {
        return isDisplayed(couponFeedback);
    }

    public void clickPlaceOrder() {
        scrollToElement(placeOrderButton);
        click(placeOrderButton, "Place Order Button");
    }

    public void removeFirstItem() {
        click(removeItemButton, "Remove Item Button");
    }

    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage);
    }

    public boolean isCheckoutOrLoginConfirmationDisplayed() {
        return isDisplayed(orderConfirmationMessage) || getCurrentUrl().contains("/login") || getCurrentUrl().contains("/order");
    }

    public boolean isOrderConfirmationDisplayed() {
        return isDisplayed(orderConfirmationMessage) || getCurrentUrl().contains("/order") || getCurrentUrl().contains("/confirmation");
    }
    
    public boolean isPlaceOrderButtonDisplayed() {
        return isDisplayed(placeOrderButton);
    }


    public boolean areCouponControlsDisplayed() {
        return isDisplayed(couponInput) && isDisplayed(applyCouponButton);
    }

    public void clickProductTitleInCart(String productName) {
        By productLink = By.xpath("//a[contains(@href,'/catalog/product') and contains(normalize-space(.), '" + productName + "')]");
        click(productLink, "Cart Product Title Link: " + productName);
    }

    
}
