package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;

public class Search extends BaseTest {

    @Test
    public void searchThailand() {
        HomePage home = new HomePage(driver);

        home.enterCity("Thailand");
        home.selectDate("07/12/2025");
        home.setTravellers(1);
        home.clickSearch();

        Assert.assertTrue(driver.getPageSource().contains("Thailand"));
    }

    @Test
    public void searchDubai() {
        HomePage home = new HomePage(driver);

        home.enterCity("Dubai");
        home.selectDate("07/12/2025");
        home.setTravellers(1);
        home.clickSearch();

        Assert.assertTrue(driver.getPageSource().contains("Dubai"));
    }
}