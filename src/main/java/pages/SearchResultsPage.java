package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SearchResultsPage extends BasePage {

    private final By productTiles = By.cssSelector("div.p-card-wrppr");
    private final By productDesc = By.className("product-desc-sub-container");
    private final By noResultMessage = By.xpath("//div[contains(@class,'dscrptn')]//h2");
    private final By filterPriceRangeTab = By.xpath("//div[@id='sticky-aggregations']//div[@class='fltr-cntnr-ttl' and normalize-space()='Fiyat']");
    private final By minPriceInput = By.cssSelector("input.fltr-srch-prc-rng-input.min");
    private final By maxPriceInput = By.cssSelector("input.fltr-srch-prc-rng-input.max");
    private final By priceSearchBtn = By.cssSelector("button.fltr-srch-prc-rng-srch");
    private final By productPrices = By.cssSelector("div.prc-box-dscntd, div.prc-box-orgnl");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasResults() {
        waitForElementVisible(productTiles);
        List<WebElement> products = driver.findElements(productTiles);
        return !products.isEmpty();
    }

    public boolean resultsContainAnyOf(String... keywords) {
        List<WebElement> productsDesc = driver.findElements(productDesc)
                .stream().
                limit(5)
                .toList();

        for (WebElement webElement : productsDesc) {
            String desc = webElement.getText().toLowerCase();

            boolean matchFound = false;
            for (String keyword : keywords) {
                if (desc.contains(keyword.toLowerCase())) {
                    matchFound = true;
                    break;
                }
            }

            if (!matchFound) {
                return false;
            }
        }
        return true;
    }

    public boolean hasNewProductsLoadedAfterScroll() {
        int initialCount = driver.findElements(productTiles).size();
        scrollDown(3000);
        try {
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(productTiles, initialCount));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isNoResultsMessageDisplayed() {
        try {
            waitForElementVisible(noResultMessage);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void selectPriceRange(double min, double max) {
        scrollToElementCentered(filterPriceRangeTab);
        clickElement(filterPriceRangeTab);
        sendKeysToInput(minPriceInput, String.valueOf(min));
        sendKeysToInput(maxPriceInput, String.valueOf(max));
        clickElement(priceSearchBtn);
    }

    public boolean areAllProductsWithinRange(double min, double max) {
        List<WebElement> products = driver.findElements(productPrices)
                .stream()
                .limit(10)
                .toList();

        for (WebElement product : products) {
            String productPrice = getProductPriceByText(product);
            if (productPrice.isEmpty()) {
                continue;
            }

            double price = Double.parseDouble(productPrice);

            if (price < min || price > max) {
                return false;
            }
        }
        return true;
    }

}
