package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By searchInput = By.cssSelector("input[data-testid='suggestion']");
    private final By searchButton = By.xpath("//i[@data-testid='search-icon']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openHomePage() {
        driver.get(BASE_URL);
        acceptCookiesIfPresent();
    }

    public void searchFor(String keyword) {
        waitForElementVisible(searchInput);
        sendKeysToInput(searchInput, keyword);
        clickWhenClickable(searchButton);
    }

}
