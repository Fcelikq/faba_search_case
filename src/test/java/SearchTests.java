import base.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;

import static org.testng.Assert.assertTrue;

public class SearchTests extends BaseTest {
    private HomePage homePage;
    private SearchResultsPage searchResultsPage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
    }

    @Test(priority = 1)
    public void searchForShoesAndVerifyResultsAndKeyword() {
        homePage.openHomePage();
        homePage.searchFor("shoes");
        assertTrue(searchResultsPage.hasResults(), "No results found for 'shoes'");
        assertTrue(searchResultsPage.resultsContainAnyOf("shoes", "ayakkabı" , "stiletto"),
                "Search keyword not present in products");
    }


    @Test(priority = 2)
    public void paginationWorks() {
        homePage.openHomePage();
        homePage.searchFor("shoes");

        assertTrue(searchResultsPage.hasResults(), "No results found for 'shoes'");
        assertTrue(searchResultsPage.hasNewProductsLoadedAfterScroll(),
                "scroll down did not load more items");
    }

    @Test(priority = 3)
    public void searchWithInvalidKeywordShowsNoResultMessage() {
        homePage.openHomePage();
        homePage.searchFor("askdjaksljdkalsjdlsak");
        assertTrue(searchResultsPage.isNoResultsMessageDisplayed(), "Expected 'ürün bulunamadı' message not displayed");
    }

    @Test(priority = 4)
    public void filterByPriceRange() {
        homePage.openHomePage();
        homePage.searchFor("shoes");
        searchResultsPage.selectPriceRange(100, 200);
        assertTrue(searchResultsPage.areAllProductsWithinRange(100, 200),
                "Some products are outside of the 100–200 TL range");
    }

}