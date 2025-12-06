package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FlightsBookingPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // these locators will likely need adjustments depending on the booking form structure
    private final By username = By.name("first_name");
    private final By email = By.name("email");
    private final By phone = By.name("phone");
    private final By passport = By.name("passport");

    private final By confirmBookingBtn = By.cssSelector("button[type='submit'].btn.btn-primary");

    public FlightsBookingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void fillPassengerDetails(String name, String mail) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(name);

        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(mail);
    }

    public void enterPhone(String p) {
        try {
            WebElement el = driver.findElement(phone);
            el.clear();
            el.sendKeys(p);
        } catch (NoSuchElementException ignored) {}
    }

    public void enterPassport(String p) {
        try {
            WebElement el = driver.findElement(passport);
            el.clear();
            el.sendKeys(p);
        } catch (NoSuchElementException ignored) {}
    }

    public void confirmBooking() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(confirmBookingBtn));
            WebElement btn = driver.findElement(confirmBookingBtn);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        } catch (Exception e) {
        }
    }
}