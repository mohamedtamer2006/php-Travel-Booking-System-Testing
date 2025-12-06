package Tests;

import Base.BaseTest;
import Pages.FlightsResultsPage;
import Pages.FlightsSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightsResultsTest extends BaseTest {

    @Test
    public void testSelectFlight() {
        FlightsSearchPage search = new FlightsSearchPage(driver);
        search.open();
        search.searchOneWay("Kuala Lumpur", "Dubai", "06-12-2025");

        FlightsResultsPage results = new FlightsResultsPage(driver);
        Assert.assertTrue(results.hasResults(), "Expected results but none found");

        // sample: read prices then select first flight
        double[] prices = results.getPrices();
        if (prices.length > 0) {
            System.out.println("First prices sample: " + prices[0]);
        }

        results.selectFirstFlight();

        // after selecting flight we expect booking form or details to open (rudimentary check)
        Assert.assertTrue(driver.getCurrentUrl().contains("/flights/") || driver.getCurrentUrl().contains("checkout"),
                "Selecting flight didn't navigate further.");
    }
}