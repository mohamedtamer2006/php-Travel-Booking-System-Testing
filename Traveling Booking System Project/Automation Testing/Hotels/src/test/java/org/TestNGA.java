package org;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.security.Key;
import java.time.Duration;
import java.util.List;

public class TestNGA {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void before_method() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority = 3)
    public void tc_35() {
        driver.get("https://phptravels.net/#");

        By hotel_btn_path = By.xpath("//a[contains(text(),'Hotels')]");
        By search_btn_path = By.xpath("//button[@type='submit']");
        By best_hotel_text_path = By.tagName("h2");

        driver.findElement(hotel_btn_path).click();
        driver.findElement(search_btn_path).click();

        WebElement best_hotel_text = driver.findElement(best_hotel_text_path);
        Assert.assertTrue(best_hotel_text.isDisplayed());
    }

    @Test(priority = 5)
    public void tc_36() {
        driver.get("https://phptravels.net/#");

        By hotel_btn_path = By.xpath("//a[contains(text(),'Hotels')]");
        By city_btn_path = By.id("select2-hotels_city-container");
        By search_btn_path = By.xpath("//button[@type='submit']");
        By travellerAndRoom_path = By.className("travellers");
        By room_path = By.name("roomInput");
        By adult_path = By.name("adults");
        By dubai_path = By.xpath("/html[1]/body[1]/span[1]/span[1]/span[2]/ul[1]/div[1]/div[1]");
        By blue_search_bar_path = By.className("new-m-main-tit__content");

        driver.findElement(hotel_btn_path).click();
        driver.findElement(city_btn_path).click();
        driver.findElement(dubai_path).click();
        driver.findElement(travellerAndRoom_path).click();

        WebElement room = driver.findElement(room_path);
        room.clear();
        room.sendKeys("0");

        WebElement adult = driver.findElement(adult_path);
        adult.clear();
        adult.sendKeys("0");

        driver.findElement(search_btn_path).click();

        WebElement blue_search_bar = driver.findElement(blue_search_bar_path);
        wait.until(ExpectedConditions.presenceOfElementLocated(blue_search_bar_path));
        Assert.assertFalse(blue_search_bar.isDisplayed());
    }

    @Test(priority = 4)
    public void tc_37() throws InterruptedException {
        driver.get("https://phptravels.net/#");

        By hotel_btn_path = By.xpath("//a[contains(text(),'Hotels')]");
        By city_btn_path = By.id("select2-hotels_city-container");
        By search_btn_path = By.xpath("//button[@type='submit']");
        By dubai_path = By.xpath("/html[1]/body[1]/span[1]/span[1]/span[2]/ul[1]/div[1]/div[1]");
        By hotel_options_path = By.className("col-md-7");

        driver.findElement(hotel_btn_path).click();
        driver.findElement(city_btn_path).click();
        driver.findElement(dubai_path).click();
        driver.findElement(search_btn_path).click();

        Thread.sleep(10000);

        List<WebElement> hotel_options = driver.findElements(hotel_options_path);
        Assert.assertFalse(hotel_options.isEmpty());
    }

    @Test(priority = 6)
    public void tc_41() {
        driver.get("https://phptravels.net/hotels/dubai/02-12-2025/03-12-2025/1/2/0/EG");

        By search_tf_path = By.className("ng-empty");
        By hotel_options_path = By.className("col-md-7");

        driver.findElement(search_tf_path).sendKeys("Carlton Tower");

        List<WebElement> hotel_options = driver.findElements(hotel_options_path);
        Assert.assertEquals(hotel_options.size(), 1);
    }

    @Test(priority = 7)
    public void tc_42() {
        driver.get("https://phptravels.net/hotels/dubai/02-12-2025/03-12-2025/1/2/0/EG");

        By modify_change_btn_path = By.xpath("//a[contains(.,'Modify Search')]");
        By country_change_btn_path = By.className("select2-selection--single");
        By countries_options_bath = By.className("to--insert");
        By checkIn_path = By.className("checkin");
        By checkOut_path = By.className("checkout");
        By search_btn_path = By.xpath("//button[@type='submit']");
        By check_ifWork_path = By.className("text-capitalize");

        driver.findElement(modify_change_btn_path).click();
        driver.findElement(country_change_btn_path).click();

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(countries_options_bath));
        List<WebElement> countries_options = driver.findElements(countries_options_bath);
        countries_options.get(3).click();

        WebElement checkIn = driver.findElement(checkIn_path);
        checkIn.clear();
        checkIn.sendKeys("18-12-2025");

        WebElement checkOut = driver.findElement(checkOut_path);
        checkOut.clear();
        checkOut.sendKeys("30-12-2025");

        driver.findElement(search_btn_path).click();

        String check_if_work = driver.findElement(check_ifWork_path).getText();
        System.out.println(check_if_work);
    }

    @Test(priority = 2)
    public void tc_14_20() {
        driver.get("https://phptravels.net/");

        By language_change_btn_path = By.xpath("(//li[@class='nav-item dropdown'])[1]");
        By all_language_path = By.className("dropdown-item");

        for (int i = 0; i < 5; i++) {
            wait.until(ExpectedConditions.presenceOfElementLocated(language_change_btn_path));
            driver.findElement(language_change_btn_path).click();
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(all_language_path));
            List<WebElement> all_language = driver.findElements(all_language_path);
            all_language.get(i).click();
        }

        driver.findElement(language_change_btn_path).click();
        List<WebElement> all_language = driver.findElements(all_language_path);
        all_language.get(0).click();
    }

    @Test(priority = 1)
    public void tc_21() {
        driver.get("https://phptravels.net/");

        By currency_change_btn_path = By.className("multi_currency");
        By currency_options_path = By.className("dropdown-item");

        for (int i = 7; i < 12; i++) {
            wait.until(ExpectedConditions.presenceOfElementLocated(currency_change_btn_path));
            driver.findElement(currency_change_btn_path).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(currency_change_btn_path));
            List<WebElement> currency_options = driver.findElements(currency_options_path);
            currency_options.get(i).click();
        }

        driver.findElement(currency_change_btn_path).click();
        List<WebElement> currency_options = driver.findElements(currency_options_path);
        currency_options.get(7).click();
    }
    @Test(priority = 8)
    public void visa_tc() throws InterruptedException {
        driver.get("https://phptravels.net/");
        By visa_btn_path = By.xpath("//a[contains(text(),'Visa')]");

        WebElement visa_btn = driver.findElement(visa_btn_path);

        visa_btn.click();

        By from_country_path = By.xpath("(//span[@id='select2--container'])[1]");
        By from_country_search_path = By.className("select2-search__field");
        By to_country_path = By.xpath("(//*[@id='select2--container'])[2]");
        By date_select_path = By.name("date");
        By search_btn_path = By.xpath("(//button[@type='submit'])[1]");

        WebElement from_country =driver.findElement(from_country_path);
        WebElement to_country =driver.findElement(to_country_path);
        WebElement date_select = driver.findElement(date_select_path);
        WebElement search_btn = driver.findElement(search_btn_path);

        from_country.click();

        WebElement from_country_search =driver.findElement(from_country_search_path);
        from_country_search.click();
        from_country_search.sendKeys("Ecuador");
        from_country_search.sendKeys(Keys.ENTER);

        to_country.click();
        WebElement to_country_search = driver.findElement(from_country_search_path);
        to_country_search.click();
        to_country_search.sendKeys("Egypt");
        to_country_search.sendKeys(Keys.ENTER);

        date_select.click();
        By Day_choice_path=By.xpath("(//td[contains(@class,'day')][normalize-space()='8'])[1]");
        WebElement Day_choice = driver.findElement(Day_choice_path);
        Day_choice.click();
        search_btn.click();

        By firstName_TF_path = By.name("first_name");
        By lastName_TF_path = By.name("last_name");
        By email_path = By.xpath("(//input[@placeholder='Email'])[1]");
        By phone_path = By.name("phone");
        By numberOfDays_path = By.name("number_of_days");
        By submit_btn_path = By.id("submit");

        WebElement firstName_TF = driver.findElement(firstName_TF_path);
        WebElement lastName_TF = driver.findElement(lastName_TF_path);
        WebElement email = driver.findElement(email_path);
        WebElement phone = driver.findElement(phone_path);
        WebElement numberOfDays = driver.findElement(numberOfDays_path);
        WebElement submit_btn =driver.findElement(submit_btn_path);

        firstName_TF.sendKeys("omar");
        lastName_TF.sendKeys("ahmed");
        email.sendKeys("omarahmed734@gmail.com");
        phone.sendKeys("01095212391");
        numberOfDays.clear();
        numberOfDays.sendKeys("10");
        numberOfDays.sendKeys(Keys.ENTER);

    }

    @AfterMethod
    public void after_method() {

        if (driver != null) {
            driver.quit();
        }
    }
}