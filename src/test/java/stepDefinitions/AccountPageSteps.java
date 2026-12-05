package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.AccountPage;
import pages.CommonPage;

public class AccountPageSteps {

    CommonPage commonPage = new CommonPage(Hooks.driver);
    AccountPage accountPage = new AccountPage(Hooks.driver);

    @Given("the user navigates to the Account login page")
    public void navigateToLoginPage() {
        commonPage.clickHeaderMenu("Account");
    }

    @Then("the login form should be displayed")
    public void verifyLoginFormDisplayed() {
        Assert.assertTrue("Login form elements are not displayed",
                accountPage.isLoginFormDisplayed());
    }

    @When("the user logs in with username {string} and password {string}")
    public void loginWithCredentials(String username, String password) {
        accountPage.login(username, password);
    }

    @Then("the user should be logged into the My Account dashboard")
    public void verifyLoggedInDashboard() {
        Assert.assertTrue("User was not logged into My Account dashboard",
                accountPage.isLoggedInSuccessfully());
    }

    @When("the user enters invalid username {string}")
    public void enterInvalidUsername(String username) {
        accountPage.enterUsernameOnly(username);
    }

    @Then("a login error or login page state should be displayed")
    public void verifyLoginErrorDisplayed() {
        Assert.assertTrue("Expected login error or login page state",
                accountPage.isLoginErrorDisplayed());
    }

    @When("the user submits the login form without entering a username")
    public void submitEmptyUsername() {
        accountPage.submitEmptyUsername();
    }

    @Then("the username required field validation should trigger")
    public void verifyUsernameValidation() {
        Assert.assertTrue("Expected username required validation message",
                accountPage.isUsernameValidationTriggered());
    }

    @When("the user navigates directly to the My Account URL")
    public void navigateDirectlyToMyAccount() {
        accountPage.navigateDirectlyToMyAccount();
    }

    @When("the user logs out of the account")
    public void logoutFromAccount() {
        accountPage.clickLogout();
    }

    @Then("the URL should not contain {string}")
    public void verifyUrlDoesNotContain(String path) {
        Assert.assertFalse("Expected URL not to contain '" + path + "' but got: " + accountPage.getCurrentUrl(),
                accountPage.getCurrentUrl().contains(path));
    }
    
    //////////////////////////////////////////////////
    
    @Then("the My Account page should display the order history section")
    public void verifyOrderHistorySection() {
        Assert.assertTrue("Order history section not displayed on My Account page",
                accountPage.isOrderHistoryDisplayed());
    }

    @When("the user opens the first order from My Account order history")
    public void openFirstOrderFromHistory() {
        accountPage.openFirstOrderDetails();
    }

    @Then("the Order Details page should display order summary and total")
    public void verifyOrderDetailsPage() {
        Assert.assertTrue("Order details page content not displayed",
                accountPage.isOrderDetailsPageDisplayed());
    }
    /////////////////////////////////////////////////////
    
    @Then("the Our promise link should be displayed on the My Account page")
    public void verifyOurPromiseLinkDisplayed() {
        Assert.assertTrue("Our promise link is not displayed on My Account page",
                accountPage.isOurPromiseLinkDisplayed());
    }

    @When("the user clicks the Our promise link on the My Account page")
    public void clickOurPromiseLink() {
        accountPage.clickOurPromiseLink();
    }
////////////////////////////////
    @Then("the password input field should be masked")
    public void verifyPasswordFieldMasked() {
        Assert.assertTrue("Password field does not have type='password'",
                accountPage.isPasswordFieldMasked());
    }

    @When("the user logs in with username {string} and password {string} using Enter key")
    public void loginWithEnterKey(String username, String password) {
        accountPage.loginWithEnterKey(username, password);
    }

    @When("the user submits empty password for username {string}")
    public void submitEmptyPassword(String username) {
        accountPage.submitEmptyPasswordForUser(username);
    }

    @Then("the password required field validation should trigger")
    public void verifyPasswordValidation() {
        Assert.assertTrue("Expected password required validation message",
                accountPage.isPasswordValidationTriggered());
    }

    @Then("the order history should display Delivered status")
    public void verifyDeliveredStatusDisplayed() {
        Assert.assertTrue("Delivered status label not found in order history",
                accountPage.isDeliveredOrderStatusDisplayed());
    }

    @When("the user refreshes the browser page")
    public void refreshBrowserPage() {
        accountPage.refreshPage();
    }


}
