package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class ProductDetailsPage extends BasePage {

    private final By productTitle = By.xpath("//h3 | //h1");
    private final By productPrice = By.xpath("//*[contains(text(),'$')]");
    private final By productImage = By.cssSelector("img[src*='/productcatalog/products/']");
    private final By storeSelectDropdown = By.cssSelector("select[name='storeId']");
    private final By checkStockButton = By.xpath("//button[contains(translate(., 'CHECK STOCK', 'check stock'), 'check stock')]");
    private final By stockResultText = By.id("stockCheckResult");
    private final By quantityDropdown = By.cssSelector("select[name='quantity']");
    private final By addToCartButton = By.xpath("//button[contains(translate(., 'ADD TO CART', 'add to cart'), 'add to cart')]");
    private final By returnToListLink = By.xpath("//header//a[contains(@href,'/catalog')] | //a[contains(@href,'/catalog')]");
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return getText(productTitle, "Product Title");
    }

    public boolean areAllProductDetailsDisplayed() {
        return isDisplayed(productTitle)
                && isDisplayed(productPrice)
                && isDisplayed(productImage)
                && isDisplayed(storeSelectDropdown)
                && isDisplayed(checkStockButton)
                && isDisplayed(quantityDropdown)
                && isDisplayed(addToCartButton);
    }
    public boolean isProductImageLoaded() {
        org.openqa.selenium.WebElement img = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(productImage));
        Long naturalWidth = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return arguments[0].naturalWidth;", img);
        return naturalWidth != null && naturalWidth > 0;
    }

    public String selectMaxAvailableQuantity() {
        org.openqa.selenium.WebElement dropdown = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(quantityDropdown));
        Select select = new Select(dropdown);
        int lastIndex = select.getOptions().size() - 1;
        select.selectByIndex(lastIndex);
        String maxQty = select.getFirstSelectedOption().getText().trim();
        System.out.println("Selected maximum available quantity: " + maxQty);
        return maxQty;
    }


    public boolean areStockCheckControlsDisplayed() {
        scrollToElement(storeSelectDropdown);
        return isDisplayed(storeSelectDropdown) && isDisplayed(checkStockButton);
    }

    public List<String> getAvailableStoreLocations() {
        scrollToElement(storeSelectDropdown);
        Select select = new Select(driver.findElement(storeSelectDropdown));
        List<String> locations = new ArrayList<>();
        for (WebElement option : select.getOptions()) {
            locations.add(option.getText().trim());
        }
        return locations;
    }

    public void checkStockForStore(String storeName) {
        scrollToElement(storeSelectDropdown);
        selectByVisibleText(storeSelectDropdown, storeName, "Store Location Dropdown");
        click(checkStockButton, "Check Stock Button");
    }

    public String getSelectedStoreLocation() {
        Select select = new Select(driver.findElement(storeSelectDropdown));
        return select.getFirstSelectedOption().getText().trim();
    }

    public String getStockCheckResult() {
        return getText(stockResultText, "Stock Check Result");
    }

    public void selectQuantity(String quantity) {
        selectByVisibleText(quantityDropdown, quantity, "Quantity Dropdown");
    }

    public String getSelectedQuantity() {
        Select select = new Select(driver.findElement(quantityDropdown));
        return select.getFirstSelectedOption().getText().trim();
    }

    public void clickAddToCart() {
        click(addToCartButton, "Add to Cart Button");
    }

    public void clickReturnToList() {
        driver.navigate().back();
        System.out.println("Navigated back to Products Catalog using browser Back button");
    }

}
