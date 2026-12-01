package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CommonPage;
import pages.HomePage;

public class Home_CommonSteps {

    CommonPage commonPage = new CommonPage(Hooks.driver);
    HomePage homePage = new HomePage(Hooks.driver);

    @Given("the user is on the Gin and Juice Shop home page")
    public void verifyUserOnHomePage() {
        Assert.assertTrue("URL does not match home page",
                homePage.getCurrentUrl().contains("ginandjuice.shop"));
    }

    @Then("the page title should contain {string}")
    public void verifyPageTitle(String expectedTitle) {
        Assert.assertTrue("Actual title was: " + commonPage.getPageTitle(),
                commonPage.getPageTitle().contains(expectedTitle));
    }

    @Then("all header navigation links should be visible")
    public void verifyHeaderLinks() {
        Assert.assertTrue("One or more header links are missing",
                commonPage.areAllHeaderLinksVisible());
    }

    @Then("the home page hero banner should be displayed")
    public void verifyHeroBanner() {
        Assert.assertTrue("Hero banner is not visible",
                homePage.isHeroHeadingDisplayed());
    }
    
//////////////////////////////////////////////////////////////////

    @When("the user clicks the {string} header link")
    public void clickHeaderMenuLink(String menuName) {
        commonPage.clickHeaderMenu(menuName);
    }

    @Then("the URL should contain {string}")
    public void verifyUrlContains(String expectedPath) {
        Assert.assertTrue("Expected URL to contain '" + expectedPath + "' but got: " + homePage.getCurrentUrl(),
                homePage.getCurrentUrl().contains(expectedPath));
    }

    @Then("the user should be on the home page root URL")
    public void verifyHomeRootUrl() {
        String currentUrl = homePage.getCurrentUrl().trim();
        Assert.assertTrue("Expected root URL but got: [" + currentUrl + "]",
                currentUrl.equals("https://ginandjuice.shop/") || currentUrl.equals("https://ginandjuice.shop"));
    }

    @When("the user clicks the View All Blog Posts button")
    public void clickViewAllBlogPosts() {
        homePage.clickViewAllBlogPosts();
    }

    @Then("the newsletter subscription confirmation should be displayed")
    public void verifyNewsletterSuccess() {
        Assert.assertTrue("Newsletter subscription did not succeed",
                commonPage.isNewsletterSubscribedSuccessfully());
    }

    @When("the user clicks the {string} footer link")
    public void clickFooterMenuLink(String menuName) {
        commonPage.clickFooterMenu(menuName);
    }


    @When("the user clicks the View All Products button")
    public void clickViewAllProducts() {
        homePage.clickViewAllProducts();
    }

    @Then("featured products should be displayed on the home page")
    public void verifyFeaturedProducts() {
        Assert.assertTrue("Featured products not visible on home page",
                homePage.areFeaturedProductsDisplayed());
    }

    @When("the user clicks on the first featured product")
    public void clickFirstFeaturedProduct() {
        homePage.clickFirstFeaturedProduct();
    }

    @Then("blog previews should be displayed on the home page")
    public void verifyHomeBlogPreviews() {
        Assert.assertTrue("Blog previews not visible on home page",
                homePage.areHomeBlogPreviewsDisplayed());
    }

    @When("the user clicks on the first blog preview")
    public void clickFirstBlogPreview() {
        homePage.clickFirstHomeBlogPost();
    }

    @Then("the promotional coupon banner should be displayed")
    public void verifyPromoBanner() {
        Assert.assertTrue("Promotional coupon banner not displayed",
                homePage.isCouponPromoDisplayed());
    }

    @Then("the footer copyright section should be displayed")
    public void verifyFooterCopyright() {
        Assert.assertTrue("Footer copyright section not displayed",
                commonPage.isFooterDisplayed());
    }

    @Then("the newsletter subscription section should be displayed")
    public void verifyNewsletterSection() {
        Assert.assertTrue("Newsletter section not displayed",
                commonPage.isNewsletterSectionVisible());
    }

    @When("the user submits newsletter email {string}")
    public void submitNewsletterEmail(String email) {
        commonPage.subscribeNewsletter(email);
    }

    @Then("the newsletter email validation should trigger")
    public void verifyNewsletterValidation() {
        Assert.assertTrue("Expected email validation message did not trigger",
                commonPage.isNewsletterEmailInvalid());
    }
    
    ///////////////////////////////////////////////////////////////////////

    @Given("the user navigates directly to path {string}")
    public void navigateDirectlyToPath(String path) {
        Hooks.driver.get("https://ginandjuice.shop" + path);
    }


    @Then("the page body should not be empty")
    public void verifyPageBodyNotEmpty() {
        String bodyText = Hooks.driver.findElement(org.openqa.selenium.By.tagName("body")).getText().trim();
        Assert.assertFalse("Expected non-empty page body on 404/error page", bodyText.isEmpty());
    }

    @When("the user navigates back in the browser")
    public void navigateBackInBrowser() {
        Hooks.driver.navigate().back();
    }

}
