package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CarsSearchPage {

    WebDriver driver;
    WebDriverWait wait;

    By carsTab = By.xpath("//a[contains(text(),'Cars')]");

    By pickUpCityBox = By.xpath("(//span[@class='select2-selection--single'])[1]");
    By dropOffCityBox = By.xpath("(//span[@class='select2-selection--single'])[2]");
    By citySearchInput = By.xpath("//input[@class='select2-search__field']");

    By travelersButton = By.className("dropdown-btn");
    By adultPlusBtn = By.xpath("//div[@class='qtyInc'][1]");
    By childPlusBtn = By.xpath("//div[@class='qtyInc'][2]");

    By searchButton = By.className("search_button");

    public CarsSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openCarsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(carsTab)).click();
    }

    private void selectCity(By cityBox, String cityName) {

        wait.until(ExpectedConditions.elementToBeClickable(cityBox)).click();

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(citySearchInput));
        input.clear();
        input.sendKeys(cityName);

        By result = By.xpath("//div[contains(@class,'select2-results__option')]");
        wait.until(ExpectedConditions.elementToBeClickable(result)).click();
    }

    public void selectPickUpCity(String cityName) {
        selectCity(pickUpCityBox, cityName);
    }

    public void selectDropOffCity(String cityName) {
        selectCity(dropOffCityBox, cityName);
    }

    public void setTravelers(int adults, int children) {

        wait.until(ExpectedConditions.elementToBeClickable(travelersButton)).click();

        for (int i = 0; i < adults; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(adultPlusBtn)).click();
        }

        for (int i = 0; i < children; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(childPlusBtn)).click();
        }
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void searchCar(String pickCity, String dropCity,
                          int adults, int children) {

        openCarsTab();
        selectPickUpCity(pickCity);
        selectDropOffCity(dropCity);
        setTravelers(adults, children);

        clickSearch();
    }
}
