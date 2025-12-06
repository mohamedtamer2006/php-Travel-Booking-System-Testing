package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;


    private By cityInput = By.xpath("//input[@placeholder='Search By City']");
    private By dateInput = By.xpath("//input[@id='ToursDate']");
    private By travellersInput = By.xpath("//input[@name='travellers']");
    private By searchButton = By.xpath("//button[contains(.,'Search')]");


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }



    public void enterCity(String city) {
        driver.findElement(cityInput).click();
        driver.findElement(cityInput).sendKeys(city);


        WebElement option = driver.findElement(By.xpath("//li[contains(.,'" + city + "')]"));
        option.click();
    }

    public void selectDate(String date) {

        WebElement dateField = driver.findElement(dateInput);
        dateField.clear();
        dateField.sendKeys(date);
    }

    public void setTravellers(int num) {
        WebElement travellers = driver.findElement(travellersInput);
        travellers.clear();
        travellers.sendKeys(String.valueOf(num));
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();

    }
    public void goToTours() {
        driver.findElement(By.xpath("//a[contains(text(), 'Tours')]")).click();
    }
}