package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.ToursResultsPage;
import Base.BaseTest;

public class FilterTests extends BaseTest {

    @Test
    public void filterByStarRating() {
        HomePage homepage = new HomePage(driver);
        homepage.goToTours();
        ToursResultsPage resultsPage = new ToursResultsPage(driver);
        resultsPage.filterByStars(4);
        Assert.assertTrue(resultsPage.verifyAllToursHaveStars(4), "Not all tours have 4 stars");
    }

    @Test
    public void filterByPriceRange() {
        HomePage homepage = new HomePage(driver);
        homepage.goToTours();
        ToursResultsPage resultsPage = new ToursResultsPage(driver);
        resultsPage.setPriceRange(100, 500);
        Assert.assertTrue(resultsPage.verifyToursWithinPrice(100, 500), "Some tours are outside the price range");
    }
}
