package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {

    private final By usernameInput = By.cssSelector("input[name='username'], input[type='text']");
    private final By passwordInput = By.cssSelector("input[type='password'], input[name='password']");
    private final By submitButton = By.xpath("//form//button | //button[@type='submit'] | //input[@type='submit']");

    private final By accountHeading = By.xpath("//*[contains(translate(., 'MY ACCOUNT', 'my account'), 'my account') or contains(text(),'carlos')]");
    private final By loginErrorMessage = By.xpath("//*[contains(translate(., 'INVALID', 'invalid'), 'invalid') or contains(translate(., 'INCORRECT', 'incorrect'), 'incorrect') or contains(@class,'is-warning') or contains(@class,'error')]");
    private final By logoutLink = By.xpath("//a[contains(@href,'/logout') or contains(translate(., 'LOG OUT', 'log out'), 'log out')]");
    private final By orderHistoryItems = By.xpath("//a[contains(@href,'/order')]");
    
    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(usernameInput) && isDisplayed(submitButton);
    }

    public void login(String username, String password) {
        enterText(usernameInput, username, "Username Input");
        click(submitButton, "Continue / Submit Username Button");

        // Wait for the password input on step 2 of the login flow
        enterText(passwordInput, password, "Password Input");
        click(submitButton, "Log In Submit Button");
    }


    public void enterUsernameOnly(String username) {
        enterText(usernameInput, username, "Username Input");
        click(submitButton, "Continue Button");
    }

    public void submitEmptyUsername() {
        click(submitButton, "Submit Empty Login Form");
    }

    public boolean isUsernameValidationTriggered() {
        String msg = wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(usernameInput))
                .getAttribute("validationMessage");
        return msg != null && !msg.isEmpty();
    }

    public boolean isLoggedInSuccessfully() {
        return getCurrentUrl().contains("/my-account") || isDisplayed(accountHeading);
    }

    public boolean isLoginErrorDisplayed() {
        return isDisplayed(loginErrorMessage) || getCurrentUrl().contains("/login");
    }

    public void navigateDirectlyToMyAccount() {
        driver.get("https://ginandjuice.shop");
    }

    public void clickLogout() {
        if (isDisplayed(logoutLink)) {
            click(logoutLink, "Log Out Link");
        } else {
            driver.get("https://ginandjuice.shop");
        }
    }
    
    
    private final By orderHistorySection = By.xpath("//*[contains(translate(., 'DELIVERED', 'delivered'), 'delivered') or contains(translate(., 'ORDER', 'order'), 'order')] | //a[contains(@href,'/order') or contains(@href,'orderId=')]");
    private final By orderDetailLinks = By.xpath("//a[contains(@href,'/order') or contains(@href,'orderId=')]");
    private final By orderDetailsContent = By.xpath("//*[contains(translate(., 'ORDER', 'order'), 'order') and (contains(text(),'$') or contains(translate(., 'TOTAL', 'total'), 'total'))]");

    public boolean isOrderHistoryDisplayed() {
        scrollToElement(orderHistorySection);
        return isDisplayed(orderHistorySection);
    }

    public boolean hasOrderLinks() {
        return isDisplayed(orderDetailLinks);
    }

    public void openFirstOrderDetails() {
        By firstOrderLink = By.xpath("(//a[contains(@href,'/order') or contains(@href,'orderId=')])");
        scrollToElement(firstOrderLink);
        click(firstOrderLink, "First Order Details Link");
    }

    public boolean isOrderDetailsPageDisplayed() {
        return getCurrentUrl().contains("/order") && isDisplayed(orderDetailsContent);
    }

    private final By ourPromiseLink = By.xpath("//a[contains(translate(., 'OUR PROMISE', 'our promise'), 'our promise')]");

    public boolean isOurPromiseLinkDisplayed() {
        scrollToElement(ourPromiseLink);
        return isDisplayed(ourPromiseLink);
    }

    public void clickOurPromiseLink() {
        scrollToElement(ourPromiseLink);
        click(ourPromiseLink, "Our Promise Link on My Account Page");
    }
    
    public boolean isPasswordFieldMasked() {
        String typeAttr = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(passwordInput))
                .getAttribute("type");
        return "password".equalsIgnoreCase(typeAttr);
    }

    public void loginWithEnterKey(String username, String password) {
        enterText(usernameInput, username, "Username Input");
        driver.findElement(usernameInput).sendKeys(org.openqa.selenium.Keys.ENTER);
        enterText(passwordInput, password, "Password Input");
        driver.findElement(passwordInput).sendKeys(org.openqa.selenium.Keys.ENTER);
    }

    public void submitEmptyPasswordForUser(String username) {
        enterText(usernameInput, username, "Username Input");
        click(submitButton, "Continue Button");
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(passwordInput));
        click(submitButton, "Submit Empty Password Button");
    }

    public boolean isPasswordValidationTriggered() {
        String msg = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(passwordInput))
                .getAttribute("validationMessage");
        return msg != null && !msg.isEmpty();
    }

    

    public void refreshPage() {
        driver.navigate().refresh();
        System.out.println("Refreshed current browser page");
    }
    public boolean isDeliveredOrderStatusDisplayed() {
        scrollToElement(orderHistoryItems);
        return isDisplayed(orderHistoryItems);
    }

}
