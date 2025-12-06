package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.ToursResultsPage;
import Pages.TourDetailsPage;
import Base.BaseTest;

public class BookingTests extends BaseTest {

    @Test
    public void bookTourBasic() {
        HomePage homepage = new HomePage(driver);
        homepage.goToTours();
        ToursResultsPage resultsPage = new ToursResultsPage(driver);
        resultsPage.selectTour(1);
        TourDetailsPage detailsPage = new TourDetailsPage(driver);
        detailsPage.bookTour();
        Assert.assertTrue(detailsPage.verifyBookingPageOpened(), "Booking page did not open");
    }

    @Test
    public void bookTourWithTravelers() {
        HomePage homepage = new HomePage(driver);
        homepage.goToTours();
        ToursResultsPage resultsPage = new ToursResultsPage(driver);
        resultsPage.selectTour(1);
        TourDetailsPage detailsPage = new TourDetailsPage(driver);
        detailsPage.setNumberOfTravelers(3);
        detailsPage.bookTour();
        Assert.assertTrue(detailsPage.verifyTravelersCount(3), "Traveler count is not correct");
    }
}