package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FlightsConfirmationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Basic confirmation indicators (replace if site has specific text/id)
    private By confirmationMessage = By.xpath("//*[contains(text(),'Booking Confirmed') or contains(text(),'Booking Confirmation') or contains(text(),'Thank you')]");

    public FlightsConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public boolean isBookingConfirmed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage));
            return driver.findElement(confirmationMessage).isDisplayed();
        } catch (TimeoutException | NoSuchElementException ex) {
            return false;
        }
    }
}
