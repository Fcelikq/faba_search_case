package base;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor js;
    public static final String BASE_URL = "https://www.trendyol.com/";

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
    }

    public void clickWhenClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        clickElement(locator);
    }

    public void sendKeysToInput(By locator, String keyword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(keyword);
    }

    public void scrollToElementCentered(By locator) {
        WebElement element = driver.findElement(locator);
        js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
    }

    public void scrollDown(int pixels) {
        js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
    }

    public void waitForElementVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickElement(By locator) {
        driver.findElement(locator).click();
    }

    public String getProductPriceByText(WebElement element){
        return element.getText().replaceAll("[^0-9]", "");
    }
    public void acceptCookiesIfPresent() {
        try {
            By acceptCookiesButton = By.id("onetrust-accept-btn-handler");
            waitForElementVisible(acceptCookiesButton);
            clickElement(acceptCookiesButton);
        } catch (Exception ignored) {
        }
    }
}