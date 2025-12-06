package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CarsBookingPage {

    WebDriver driver;
    WebDriverWait wait;

    By carsTab = By.xpath("//a[contains(text(),'Cars')]");
    By firstRecommendedBookNow = By.xpath("//button[contains(text(), 'Book Now')][1]");

    By firstName = By.cssSelector("#p-first-name");
    By lastName = By.cssSelector("#p-last-name");
    By email = By.cssSelector("#p-email");
    By phone = By.cssSelector("#p-phone");
    By address = By.cssSelector("#p-address");

    By traveler1First = By.name("firstname_1");
    By traveler1Last = By.name("lastname_1");

    By traveler2First = By.name("firstname_2");
    By traveler2Last = By.name("lastname_2");

    By termsConditions = By.cssSelector("#agreechb");
    By confirmButton = By.cssSelector("#booking");


    public CarsBookingPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    private void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    private void click(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
    }

    public void openBookingFromRecommended() {
        click(carsTab);

        WebElement bookNowBtn = wait.until(ExpectedConditions.elementToBeClickable(firstRecommendedBookNow));

        bookNowBtn.sendKeys("");

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }

    }

    public void bookCar(
            String fName, String lName, String emailAddr, String phoneNum, String Addr,
            String t1Fname, String t1Lname,
            String t2Fname, String t2Lname
    ) {
        type(firstName, fName);
        type(lastName, lName);
        type(email, emailAddr);
        type(phone, phoneNum);
        type(address, Addr);

        type(traveler1First, t1Fname);
        type(traveler1Last, t1Lname);

        type(traveler2First, t2Fname);
        type(traveler2Last, t2Lname);

        click(termsConditions);

        click(confirmButton);
    }

    public void openAndBookCar(
            String fName, String lName, String emailAddr, String phoneNum, String Addr,
            String t1Fname, String t1Lname,
            String t2Fname, String t2Lname
    ) {
        openBookingFromRecommended();
        bookCar(fName, lName, emailAddr, phoneNum, Addr,
                t1Fname, t1Lname,
                t2Fname, t2Lname);
    }
}
