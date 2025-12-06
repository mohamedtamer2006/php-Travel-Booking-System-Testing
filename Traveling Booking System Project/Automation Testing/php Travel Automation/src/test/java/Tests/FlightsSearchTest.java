package Tests;

import Base.BaseTest;
import Pages.FlightsSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightsSearchTest extends BaseTest {

    @Test
    public void testSearchFlight() {
        FlightsSearchPage search = new FlightsSearchPage(driver);
        search.open();
        search.searchOneWay("Cairo", "Dubai", "30-12-2025");

        Assert.assertTrue(search.isSearchSuccessful(), "Search didn't navigate to results page");
    }
}