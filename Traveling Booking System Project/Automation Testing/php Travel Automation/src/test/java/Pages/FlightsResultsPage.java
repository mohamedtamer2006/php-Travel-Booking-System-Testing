package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class FlightsResultsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;


    private final By flightCards = By.cssSelector("a.hover-primary.rounded-4.d-flex.p-3.px-4.fadeout.waves-effect");
    private final By priceSmall = By.cssSelector("div.col-5.d-flex.flex-column.align-items-end p.m-0.text-muted small");

    public FlightsResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean hasResults() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(flightCards));
            List<WebElement> list = driver.findElements(flightCards);
            return list.size() > 0;
        } catch (TimeoutException toe) {
            return false;
        }
    }

    public void selectFirstFlight() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(flightCards));
        List<WebElement> list = driver.findElements(flightCards);
        if (list.isEmpty()) throw new NoSuchElementException("No flights found");
        WebElement first = list.get(0);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", first);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", first);
    }


    public double[] getPrices() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(flightCards));
        List<WebElement> cards = driver.findElements(flightCards);
        return cards.stream().mapToDouble(card -> {
            try {
                WebElement priceEl = card.findElement(By.cssSelector("div.col-5.d-flex.flex-column.align-items-end p.m-0.text-muted small"));
                String txt = priceEl.getText(); // e.g. "From USD 100.00"
                // extract number
                String num = txt.replaceAll("[^0-9\\.]", "");
                return Double.parseDouble(num);
            } catch (Exception e) {
                return Double.NaN;
            }
        }).filter(d -> !Double.isNaN(d)).toArray();
    }
}