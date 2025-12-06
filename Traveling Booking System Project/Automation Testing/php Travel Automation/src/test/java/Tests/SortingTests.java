package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.ToursResultsPage;
import Base.BaseTest;

public class SortingTests extends BaseTest {

    @Test
    public void sortLowestToHighest() {
        HomePage homepage = new HomePage(driver);
        homepage.goToTours();
        ToursResultsPage resultsPage = new ToursResultsPage(driver);
        resultsPage.sortByPriceLowToHigh();
        Assert.assertTrue(resultsPage.verifyPricesAscending(), "Prices are not sorted from lowest to highest");
    }

    @Test
    public void sortHighestToLowest() {
        HomePage homepage = new HomePage(driver);
        homepage.goToTours();
        ToursResultsPage resultsPage = new ToursResultsPage(driver);
        resultsPage.sortByPriceHighToLow();
        Assert.assertTrue(resultsPage.verifyPricesDescending(), "Prices are not sorted from highest to lowest");
    }
}
