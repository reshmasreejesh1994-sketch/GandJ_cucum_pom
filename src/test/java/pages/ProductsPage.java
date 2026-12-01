package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage extends BasePage {

    private final By searchInput = By.cssSelector("input[name='search'], input[type='search'], input[placeholder*='Search']");
    private final By searchButton = By.xpath("//button[contains(translate(., 'SEARCH', 'search'), 'search')]");
    private final By productCards = By.xpath("//a[contains(@href,'/catalog/product')]");
    private final By productTitles = By.xpath("//section//h3 | //div[contains(@class,'product')]//h3");
    private final By productPrices = By.xpath("//*[contains(text(),'$')]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public int getDisplayedProductCount() {
        List<WebElement> cards = driver.findElements(productCards);
        return cards.size();
    }

    public boolean areProductCardsComplete() {
        return getDisplayedProductCount() > 0
                && isDisplayed(productTitles)
                && isDisplayed(productPrices);
    }

    public void selectCategory(String categoryName) {
        By categoryLink = By.xpath("//a[contains(@href,'category=') and contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + categoryName.toLowerCase() + "')] | //a[normalize-space()='" + categoryName + "']");
        click(categoryLink, "Category: " + categoryName);
    }

    public void searchProduct(String keyword) {
        enterText(searchInput, keyword, "Product Search Input");
        click(searchButton, "Search Button");
    }

    public void openProductByName(String productName) {
        By productLink = By.xpath("//h3[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + productName.toLowerCase() + "')]/following::a[contains(@href,'/catalog/product')][1] | //a[contains(@href,'/catalog/product') and contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + productName.toLowerCase() + "')]");
        scrollToElement(productLink);
        click(productLink, "Product Card: " + productName);
    }

    public void openFirstAvailableProduct() {
        By firstProduct = By.xpath("(//a[contains(@href,'/catalog/product')])[1]");
        scrollToElement(firstProduct);
        click(firstProduct, "First Product Card");
    }
}
