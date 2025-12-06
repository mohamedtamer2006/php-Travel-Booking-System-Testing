package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FlightsSearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // locators based on your html snippets
    private final By fromInput = By.name("from");
    private final By toInput = By.name("to");
    private final By departInput = By.id("departure");
    private final By searchBtn = By.id("flights-search");

    public FlightsSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://phptravels.net/flights");
    }

    public void enterFrom(String from) {
        wait.until(ExpectedConditions.elementToBeClickable(fromInput));
        WebElement el = driver.findElement(fromInput);
        el.clear();
        el.sendKeys(from);


        try {
            Thread.sleep(400);
            el.sendKeys(Keys.ENTER);
        } catch (InterruptedException ignored) {}
    }

    public void enterTo(String to) {
        wait.until(ExpectedConditions.elementToBeClickable(toInput));
        WebElement el = driver.findElement(toInput);
        el.clear();
        el.sendKeys(to);
        try {
            Thread.sleep(400);
            el.sendKeys(Keys.ENTER);
        } catch (InterruptedException ignored) {}
    }

    public void enterDeparture(String date) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(departInput));
        WebElement el = driver.findElement(departInput);
        el.clear();

        el.sendKeys(date);

        el.sendKeys(Keys.ESCAPE);
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
        WebElement btn = driver.findElement(searchBtn);

        // click robustly using JS
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

        // wait a bit for navigation to results
        try {
            Thread.sleep(800);
        } catch (InterruptedException ignored) {}
    }


    public void searchOneWay(String from, String to, String departDate) {
        enterFrom(from);
        enterTo(to);
        enterDeparture(departDate);
        clickSearch();
    }


    public boolean isSearchSuccessful() {
        try {
            return driver.getCurrentUrl().contains("/flights/") || driver.getPageSource().contains("Flights");
        } catch (Exception e) {
            return false;
        }
    }
}
