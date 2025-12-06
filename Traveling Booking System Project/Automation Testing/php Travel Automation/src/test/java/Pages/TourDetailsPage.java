package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TourDetailsPage {

    WebDriver driver;


    public TourDetailsPage(WebDriver driver) {
        this.driver = driver;
    }


    By bookNowButton = By.xpath("//button[text()='Book Now']");
    By travelersInput = By.id("guests");
    By bookingConfirmation = By.cssSelector(".booking-confirmation");


    public void setNumberOfTravelers(int count) {
        driver.findElement(travelersInput).clear();
        driver.findElement(travelersInput).sendKeys(String.valueOf(count));
    }

    public void bookTour() {
        driver.findElement(bookNowButton).click();
    }

    public boolean verifyBookingPageOpened() {
        return driver.findElement(bookingConfirmation).isDisplayed();
    }

    public boolean verifyTravelersCount(int expectedCount) {
        int actualCount = Integer.parseInt(driver.findElement(travelersInput).getAttribute("value"));
        return actualCount == expectedCount;
    }
}