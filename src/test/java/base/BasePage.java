package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void navigateTo(String url) {
        driver.get(url);
        System.out.println("Navigated to: " + url);
    }

    protected void click(By locator, String elementName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
            System.out.println("Clicked on: " + elementName);
        } catch (Exception e) {
            System.err.println("Failed to click on: " + elementName);
            throw e;
        }
    }

    protected void enterText(By locator, String text, String elementName) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
            System.out.println("Entered '" + text + "' into: " + elementName);
        } catch (Exception e) {
            System.err.println("Failed to enter text into: " + elementName);
            throw e;
        }
    }

    protected String getText(By locator, String elementName) {
        try {
            String text = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
            System.out.println("Got text '" + text + "' from: " + elementName);
            return text;
        } catch (Exception e) {
            System.err.println("Failed to get text from: " + elementName);
            throw e;
        }
    }

    protected void selectByVisibleText(By locator, String text, String elementName) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            new Select(element).selectByVisibleText(text);
            System.out.println("Selected '" + text + "' from: " + elementName);
        } catch (Exception e) {
            System.err.println("Failed to select '" + text + "' from: " + elementName);
            throw e;
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void scrollToElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
