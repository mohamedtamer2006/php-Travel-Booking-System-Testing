package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ToursResultsPage {

    WebDriver driver;


    public ToursResultsPage(WebDriver driver) {
        this.driver = driver;
    }


    By tourTitles = By.cssSelector(".package-title");
    By starFilter(int stars) { return By.xpath("//input[@value='" + stars + "']"); } // فلتر نجوم
    By minPrice = By.id("price-from");
    By maxPrice = By.id("price-to");
    By priceFilterButton = By.id("price-filter-btn");
    By sortDropdown = By.id("sort");
    By tourSelectButton(int index) { return By.xpath("(//a[text()='Book Now'])[" + index + "]"); } // زر Book Tour


    public void filterByStars(int stars) {
        driver.findElement(starFilter(stars)).click();
    }

    public boolean verifyAllToursHaveStars(int stars) {
        List<WebElement> tours = driver.findElements(tourTitles);
        for (WebElement tour : tours) {
            String starText = tour.findElement(By.cssSelector(".star-rating")).getText();
            int tourStars = Integer.parseInt(starText.replaceAll("\\D", ""));
            if (tourStars < stars) return false;
        }
        return true;
    }

    public void setPriceRange(int min, int max) {
        driver.findElement(minPrice).clear();
        driver.findElement(minPrice).sendKeys(String.valueOf(min));
        driver.findElement(maxPrice).clear();
        driver.findElement(maxPrice).sendKeys(String.valueOf(max));
        driver.findElement(priceFilterButton).click();
    }

    public boolean verifyToursWithinPrice(int min, int max) {
        List<WebElement> tours = driver.findElements(tourTitles);
        for (WebElement tour : tours) {
            String priceText = tour.findElement(By.cssSelector(".price")).getText().replaceAll("[^0-9]", "");
            int price = Integer.parseInt(priceText);
            if (price < min || price > max) return false;
        }
        return true;
    }

    public void sortByPriceLowToHigh() {
        WebElement dropdown = driver.findElement(sortDropdown);
        dropdown.sendKeys("Price: Low to High");
    }

    public void sortByPriceHighToLow() {
        WebElement dropdown = driver.findElement(sortDropdown);
        dropdown.sendKeys("Price: High to Low");
    }

    public boolean verifyPricesAscending() {
        List<WebElement> tours = driver.findElements(tourTitles);
        int previousPrice = 0;
        for (WebElement tour : tours) {
            int price = Integer.parseInt(tour.findElement(By.cssSelector(".price")).getText().replaceAll("[^0-9]", ""));
            if (price < previousPrice) return false;
            previousPrice = price;
        }
        return true;
    }

    public boolean verifyPricesDescending() {
        List<WebElement> tours = driver.findElements(tourTitles);
        int previousPrice = Integer.MAX_VALUE;
        for (WebElement tour : tours) {
            int price = Integer.parseInt(tour.findElement(By.cssSelector(".price")).getText().replaceAll("[^0-9]", ""));
            if (price > previousPrice) return false;
            previousPrice = price;
        }
        return true;
    }

    public void selectTour(int index) {
        driver.findElement(tourSelectButton(index)).click();
    }
}