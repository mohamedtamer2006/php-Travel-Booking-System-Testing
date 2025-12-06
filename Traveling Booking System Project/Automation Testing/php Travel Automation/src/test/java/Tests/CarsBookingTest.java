package Tests;

import Base.BaseTest;
import Pages.CarsBookingPage;
import org.testng.annotations.Test;

public class CarsBookingTest extends BaseTest {

    @Test
    public void testBooking_071() {
        CarsBookingPage bookingPage = new CarsBookingPage(driver);
        bookingPage.openAndBookCar(
                "Mohamed", "Tamer", "mohamed@example.com", "0123456789", "Cairo",
                "John", "Doe",
                "Sara", "Ali"
        );
        System.out.println("Booking Test 1 executed successfully.");
    }

    @Test
    public void testBooking_072() {
        CarsBookingPage bookingPage = new CarsBookingPage(driver);
        bookingPage.openAndBookCar(
                "Ahmed", "Ali", "ahmed@example.com", "0112233445", "Giza",
                "Ali", "Hassan",
                "", "Sayed"
        );
        System.out.println("Booking Test 2 executed successfully.");
    }

    @Test
    public void testBooking_073() {
        CarsBookingPage bookingPage = new CarsBookingPage(driver);
        bookingPage.openAndBookCar(
                "Sara", "Mohamed", "sara@example.com", "01233445566", "Alexandria",
                "Laila", "Mohamed",
                "Omar", ""
        );
        System.out.println("Booking Test 3 executed successfully.");
    }

    @Test
    public void testBooking_074() {
        CarsBookingPage bookingPage = new CarsBookingPage(driver);
        bookingPage.openAndBookCar(
                "Ali", "Hassan", "ali@example.com", "01011223344", "Riyadh",
                "", "Hassan",
                "Noor", "Ali"
        );
        System.out.println("Booking Test 4 executed successfully.");
    }

    @Test
    public void testBooking_075() {
        CarsBookingPage bookingPage = new CarsBookingPage(driver);
        bookingPage.openAndBookCar(
                "John", "Doe", "john@example.com", "01122334455", "London",
                "Jane", "",
                "Mark", "Smith"
        );
        System.out.println("Booking Test 5 executed successfully.");
    }
}
