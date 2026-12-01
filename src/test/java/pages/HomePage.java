package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    // Hero & Promotional Banners
    private final By heroBannerHeading = By.xpath("//section//h1 | //section//h2 | //div[contains(@class,'hero')]");
    private final By viewAllProductsBtn = By.xpath("//a[contains(@href,'/catalog') and contains(translate(., 'VIEW ALL PRODUCTS', 'view all products'), 'view all products')]");

    // Featured Products Section on Home Page
    private final By featuredProductLinks = By.xpath("//a[contains(@href,'/catalog/product')]");
    private final By firstFeaturedProduct = By.xpath("(//a[contains(@href,'/catalog/product')])");

    // Featured Blog / Story Section on Home Page
    private final By homeBlogPostLinks = By.xpath("//a[contains(@href,'/blog/post')]");
    private final By firstHomeBlogPost = By.xpath("(//a[contains(@href,'/blog/post')])");

    // Coupon Banner on Home Page
    private final By couponPromoSection = By.xpath("//*[contains(translate(., '20% OFF', '20% off'), '20% off') or contains(translate(., 'COUPON', 'coupon'), 'coupon')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeroHeadingDisplayed() {
        return isDisplayed(heroBannerHeading);
    }

    public void clickViewAllProducts() {
        click(viewAllProductsBtn, "View All Products Button");
    }

    public boolean areFeaturedProductsDisplayed() {
        scrollToElement(firstFeaturedProduct);
        return isDisplayed(featuredProductLinks);
    }

    public void clickFirstFeaturedProduct() {
        scrollToElement(firstFeaturedProduct);
        click(firstFeaturedProduct, "First Featured Product on Home Page");
    }

    public boolean areHomeBlogPreviewsDisplayed() {
        scrollToElement(firstHomeBlogPost);
        return isDisplayed(homeBlogPostLinks);
    }

    public void clickFirstHomeBlogPost() {
        scrollToElement(firstHomeBlogPost);
        click(firstHomeBlogPost, "First Blog Preview on Home Page");
    }

    public boolean isCouponPromoDisplayed() {
        scrollToElement(couponPromoSection);
        return isDisplayed(couponPromoSection);
    }
    
    private final By viewAllBlogPostsBtn = By.xpath("//a[contains(@href,'/blog') and contains(translate(., 'VIEW ALL BLOG POSTS', 'view all blog posts'), 'view all blog posts')]");

    public void clickViewAllBlogPosts() {
        scrollToElement(viewAllBlogPostsBtn);
        click(viewAllBlogPostsBtn, "View All Blog Posts Button");
    }

}
