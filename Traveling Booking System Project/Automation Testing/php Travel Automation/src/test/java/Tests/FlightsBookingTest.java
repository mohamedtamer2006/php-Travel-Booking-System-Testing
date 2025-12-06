package Tests;

import Base.BaseTest;
import Pages.FlightsBookingPage;
import Pages.FlightsResultsPage;
import Pages.FlightsSearchPage;
import org.testng.annotations.Test;

public class FlightsBookingTest extends BaseTest {

    @Test
    public void testCompleteBookingFlow() {
        FlightsSearchPage search = new FlightsSearchPage(driver);
        search.open();
        search.searchOneWay("Delhi", "Moscow", "06-12-2025");

        FlightsResultsPage results = new FlightsResultsPage(driver);
        if (!results.hasResults()) {
            throw new AssertionError("No flights found to continue booking test.");
        }

        results.selectFirstFlight();

        FlightsBookingPage booking = new FlightsBookingPage(driver);

        // fill required fields (these locators were guessed; update if your page differs)
        booking.fillPassengerDetails("Mohamed Tamer", "mohamed.tamer@example.com");
        booking.enterPhone("01200660007");
        booking.enterPassport("4685221257954");
        booking.confirmBooking();


    }
}