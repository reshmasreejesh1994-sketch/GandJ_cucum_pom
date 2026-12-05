package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.Blog_OurStoryPage;
import pages.CommonPage;

public class BlogStoryPageSteps {

    CommonPage commonPage = new CommonPage(Hooks.driver);
    Blog_OurStoryPage blogPage = new Blog_OurStoryPage(Hooks.driver);

    @Given("the user navigates to the Blog page")
    public void navigateToBlogPage() {
        commonPage.clickHeaderMenu("Blog");
    }

    @Then("the blog page should display post cards with titles")
    public void verifyBlogCardsComplete() {
        Assert.assertTrue("Blog post cards or titles are missing",
                blogPage.areBlogCardsComplete());
    }

    @When("the user searches the blog for {string}")
    public void searchBlogFor(String keyword) {
        blogPage.searchBlog(keyword);
    }

    @Then("matching blog posts should be displayed")
    public void verifyMatchingBlogPosts() {
        Assert.assertTrue("Expected at least 1 blog post but found 0",
                blogPage.getDisplayedPostCount() > 0);
    }

    @Then("no blog posts should be displayed")
    public void verifyNoBlogPosts() {
        Assert.assertEquals("Expected 0 blog posts for invalid search",
                0, blogPage.getDisplayedPostCount());
    }

    @When("the user opens the first blog post")
    public void openFirstBlogPost() {
        blogPage.openFirstBlogPost();
    }

    @When("the user opens the blog post titled {string}")
    public void openBlogPostByTitle(String postTitle) {
        blogPage.openBlogPostByTitle(postTitle);
    }

    @Then("the full blog article content should be displayed")
    public void verifyArticleContent() {
        Assert.assertTrue("Blog article heading, body, or image is missing",
                blogPage.isArticleContentDisplayed());
    }

    @When("the user navigates back to the Blog listing")
    public void navigateBackToBlog() {
        blogPage.clickBackToBlog();
    }

    @Given("the user navigates to the Our story page")
    public void navigateToOurStoryPage() {
        commonPage.clickHeaderMenu("Our story");
    }

    @Then("the Our story page should display heading and story content")
    public void verifyOurStoryContent() {
        Assert.assertTrue("Our story heading or content is missing",
                blogPage.isOurStoryContentDisplayed());
    }
    @Then("all blog images should load properly")
    public void verifyAllBlogImagesLoaded() {
        Assert.assertTrue("One or more blog images failed to load (naturalWidth = 0)",
                blogPage.areAllBlogImagesLoaded());
    }

    @When("the user searches the blog for {string} using Enter key")
    public void searchBlogWithEnter(String keyword) {
        blogPage.searchBlogWithEnterKey(keyword);
    }

}
