package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Blog_OurStoryPage extends BasePage {

    // Blog Listing Page Locators
    private final By blogSearchInput = By.cssSelector("input[name='search'], input[type='search'], input[placeholder*='Search']");
    private final By blogSearchButton = By.xpath("//button[contains(translate(., 'SEARCH', 'search'), 'search')] | //input[@type='submit']");
    private final By blogPostLinks = By.xpath("//a[contains(@href,'/blog/post')]");
    private final By blogPostTitles = By.xpath("//h2 | //h3");

    // Blog Post Details Locators
    private final By articleTitle = By.xpath("//h1 | //h2 | //h3");
    private final By articleBody = By.xpath("//p");
    private final By articleImage = By.cssSelector("img[src*='/blog/posts/']");
    private final By backToBlogLink = By.xpath("//section//a[contains(@href,'/blog')] | //a[contains(@href,'/blog') and not(ancestor::header) and not(ancestor::nav)]");

    // Our Story (/about) Page Locators
    private final By ourStoryHeading = By.xpath("//h1 | //h2");
    private final By ourStoryParagraphs = By.xpath("//p");

    public Blog_OurStoryPage(WebDriver driver) {
        super(driver);
    }

    public int getDisplayedPostCount() {
        isDisplayed(blogPostLinks);
        List<WebElement> posts = driver.findElements(blogPostLinks);
        return posts.size();
    }

    public boolean areBlogCardsComplete() {
        return getDisplayedPostCount() > 0 && isDisplayed(blogPostTitles);
    }

    public void searchBlog(String keyword) {
        enterText(blogSearchInput, keyword, "Blog Search Input");
        if (isDisplayed(blogSearchButton)) {
            click(blogSearchButton, "Blog Search Button");
        } else {
            driver.findElement(blogSearchInput).sendKeys(Keys.ENTER);
        }
    }
    
    public boolean areAllBlogImagesLoaded() {
        java.util.List<WebElement> images = driver.findElements(articleImage);
        if (images.isEmpty()) {
            return false;
        }
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        for (WebElement img : images) {
            Long width = (Long) js.executeScript("return arguments[0].naturalWidth;", img);
            if (width == null || width <= 0) {
                return false;
            }
        }
        return true;
    }

    public void searchBlogWithEnterKey(String keyword) {
        enterText(blogSearchInput, keyword, "Blog Search Input");
        driver.findElement(blogSearchInput).sendKeys(Keys.ENTER);
    }


    public void openFirstBlogPost() {
        By firstPost = By.xpath("(//a[contains(@href,'/blog/post')])");
        scrollToElement(firstPost);
        click(firstPost, "First Blog Post Card");
    }

    public void openBlogPostByTitle(String postTitle) {
        By postLink = By.xpath("//h2[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + postTitle.toLowerCase() + "')]/following::a[contains(@href,'/blog/post')]");
        scrollToElement(postLink);
        click(postLink, "Blog Post Card: " + postTitle);
    }

    public boolean isArticleContentDisplayed() {
        return isDisplayed(articleTitle)
                && isDisplayed(articleBody)
                && isDisplayed(articleImage);
    }

    public void clickBackToBlog() {
        if (isDisplayed(backToBlogLink)) {
            scrollToElement(backToBlogLink);
            click(backToBlogLink, "Back to Blog Link");
        } else {
            click(By.xpath("//a[contains(@href,'/blog')]"), "Header Blog Link");
        }
    }

    public boolean isOurStoryContentDisplayed() {
        return isDisplayed(ourStoryHeading) && isDisplayed(ourStoryParagraphs);
    }
}
