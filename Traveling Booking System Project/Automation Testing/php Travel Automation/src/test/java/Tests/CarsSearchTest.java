package Tests;

import Base.BaseTest;
import Pages.CarsSearchPage;
import org.testng.annotations.Test;

public class CarsSearchTest extends BaseTest {

    private void safeSearch(
            CarsSearchPage page,
            String pickCity,
            String dropCity,
            int adults,
            int children
    ) throws InterruptedException {

        page.openCarsTab();

        if (!pickCity.isEmpty()) {
            page.selectPickUpCity(pickCity);
        }
        if (!dropCity.isEmpty()) {
            page.selectDropOffCity(dropCity);
        }
        if (adults > 0 || children > 0) {
            page.setTravelers(adults, children);
        }

        page.clickSearch();
    }

    @Test
    public void testValidSearch_061() throws InterruptedException {
        CarsSearchPage page = new CarsSearchPage(driver);

        safeSearch(
                page,
                "Dubai", "Abu Dhabi",
                3, 0
        );
        System.out.println("Test 1: Done");
    }

    @Test
    public void testZeroChildren_62() throws InterruptedException {
        CarsSearchPage page = new CarsSearchPage(driver);

        safeSearch(
                page,
                "Dubai", "Abu Dhabi",
                11, 0
        );
        System.out.println("Test 2: Done");
    }

    @Test
    public void testOneTraveler_064() throws InterruptedException {
        CarsSearchPage page = new CarsSearchPage(driver);

        safeSearch(
                page,
                "Dubai", "Abu Dhabi",
                1, 0
        );
        System.out.println("Test 3: Done");
    }

    @Test
    public void testSamePickupDropDates_065() throws InterruptedException {
        CarsSearchPage page = new CarsSearchPage(driver);

        safeSearch(
                page,
                "Dubai", "Dubai",
                22, 0
        );
        System.out.println("Test 4: Done");
    }

    @Test
    public void testZeroTravelers_066() throws InterruptedException {
        CarsSearchPage page = new CarsSearchPage(driver);

        safeSearch(
                page,
                "Dubai", "Abu Dhabi",
                0, 0
        );
        System.out.println("Test 5: Done");
    }
}
