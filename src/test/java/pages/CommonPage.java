package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommonPage extends BasePage {

    // Header Navigation Locators
    private final By logoLink = By.cssSelector("a[href='/']");
    private final By productsNavLink = By.xpath("//a[contains(@href,'/catalog') and contains(translate(., 'PRODUCTS', 'products'), 'products')]");
    private final By blogNavLink = By.xpath("//a[contains(@href,'/blog') and contains(translate(., 'BLOG', 'blog'), 'blog')]");
    private final By ourStoryNavLink = By.xpath("//a[contains(@href,'/about') and contains(translate(., 'OUR STORY', 'our story'), 'our story')]");
    private final By accountNavLink = By.xpath("//a[contains(@href,'/login') or contains(@href,'/my-account')]");
    private final By cartNavLink = By.xpath("//a[contains(@href,'/cart')]");
    private final By accountDropdownTrigger = By.xpath("//header//a[contains(@href,'/login') or contains(@href,'/my-account')]/ancestor::li[1] | //header//li[.//a[contains(@href,'/my-account')]]");
    private final By myAccountNavLink = By.xpath("//a[contains(@href,'/my-account')]");
    private final By cartBadgeCount = By.xpath("//a[contains(@href,'/cart')]");
    // Footer & Newsletter Locators
    private final By footerSection = By.cssSelector("footer, .footer");
    private final By copyrightText = By.xpath("//*[contains(text(),'PortSwigger')]");
    private final By newsletterSectionHeading = By.xpath("//*[contains(translate(., 'NEVER MISS A DEAL', 'never miss a deal'), 'never miss a deal')]");
    private final By subscribeTriggerOrButton = By.xpath("//button[contains(translate(., 'SUBSCRIBE', 'subscribe'), 'subscribe')]");
    private final By newsletterEmailInput = By.cssSelector("input[type='email'], input[name='email'], input[placeholder*='email']");

    //constructor and page title method
    public CommonPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    //Header Visibility & Menu Click Routing
    public boolean areAllHeaderLinksVisible() {
        return isDisplayed(logoLink)
                && isDisplayed(productsNavLink)
                && isDisplayed(blogNavLink)
                && isDisplayed(ourStoryNavLink)
                && isDisplayed(accountNavLink)
                && isDisplayed(cartNavLink);
    }

    public void clickHeaderMenu(String menuName) {
        switch (menuName.toLowerCase()) {
            case "products":
                click(productsNavLink, "Products Header Link");
                break;
            case "blog":
                click(blogNavLink, "Blog Header Link");
                break;
            case "our story":
                click(ourStoryNavLink, "Our Story Header Link");
                break;
            case "account":
                click(accountNavLink, "Account Header Link");
                break;
            case "my account":
                if (!isDisplayed(myAccountNavLink)) {
                    // Hover or click the Account icon to reveal the My account dropdown link
                    new org.openqa.selenium.interactions.Actions(driver)
                            .moveToElement(driver.findElement(accountDropdownTrigger))
                            .perform();
                }
                click(myAccountNavLink, "My Account Header Link");
                break;

            case "cart":
                click(cartNavLink, "Cart Header Link");
                break;
            case "logo":
                click(logoLink, "Brand Logo Link");
                break;
            default:
                throw new IllegalArgumentException("Unknown header menu: " + menuName);
        }
    }
    
 
    // to check initial cart zero 
    public String getHeaderCartCount() {
        String text = getText(cartBadgeCount, "Header Cart Badge").trim();
        return text.replaceAll("[^0-9]", "");
    }

    public boolean isFooterDisplayed() {
        scrollToElement(copyrightText);
        return isDisplayed(copyrightText) || isDisplayed(footerSection);
    }

    public boolean isNewsletterSectionVisible() {
        scrollToElement(newsletterSectionHeading);
        return isDisplayed(newsletterSectionHeading) && isDisplayed(subscribeTriggerOrButton);
    }

    public void subscribeNewsletter(String email) {
        scrollToElement(subscribeTriggerOrButton);
        // If email input is hidden behind a Subscribe button click, reveal it first
        if (!isDisplayed(newsletterEmailInput)) {
            click(subscribeTriggerOrButton, "Reveal Subscribe Form Button");
        }
        if (isDisplayed(newsletterEmailInput)) {
            enterText(newsletterEmailInput, email, "Newsletter Email Input");
            click(subscribeTriggerOrButton, "Submit Subscribe Button");
        }
    }

    public boolean isNewsletterEmailInvalid() {
        if (!isDisplayed(newsletterEmailInput)) {
            return true;
        }
        String validationMsg = wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(newsletterEmailInput))
                .getAttribute("validationMessage");
        return validationMsg != null && !validationMsg.isEmpty();
    }
    
    private final By newsletterSuccessMsg = By.xpath("//*[contains(translate(., 'THANK YOU', 'thank you'), 'thank you') or contains(translate(., 'SUBSCRIBED', 'subscribed'), 'subscribed') or contains(@class,'success')]");

    public void clickFooterMenu(String menuName) {
        By footerLink = By.xpath("//*[contains(text(),'PortSwigger')]/following::a[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + menuName.toLowerCase() + "')][1]");
        scrollToElement(footerLink);
        click(footerLink, "Footer Link: " + menuName);
    }

    public boolean isNewsletterSubscribedSuccessfully() {
        return isDisplayed(newsletterSuccessMsg) || !isNewsletterEmailInvalid();
    }
    //Forward navigation
    public void navigateForward() {
        driver.navigate().forward();
        System.out.println("Navigated forward in browser history");
    }

}
