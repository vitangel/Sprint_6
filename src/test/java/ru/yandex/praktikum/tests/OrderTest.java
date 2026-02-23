package ru.yandex.praktikum.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.yandex.praktikum.pageobjects.MainPage;
import ru.yandex.praktikum.pageobjects.OrderPage;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://qa-scooter.praktikum-services.ru/");
        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        orderPage = new OrderPage(driver);
    }

    @ParameterizedTest
    @MethodSource("provideOrderData")
    public void orderWithTopButton(String name, String surname, String address, String metro,
                                   String phone, String date, String rentalPeriod,
                                   String color, String comment) {
        mainPage.clickTopOrderButton();
        fillOrderForm(name, surname, address, metro, phone, date, rentalPeriod, color, comment);
        assertTrue(orderPage.isOrderSuccessDisplayed(), "Заказ не был успешно оформлен");
    }

    @ParameterizedTest
    @MethodSource("provideOrderData")
    public void orderWithBottomButton(String name, String surname, String address, String metro,
                                      String phone, String date, String rentalPeriod,
                                      String color, String comment) {
        mainPage.clickBottomOrderButton();
        fillOrderForm(name, surname, address, metro, phone, date, rentalPeriod, color, comment);
        assertTrue(orderPage.isOrderSuccessDisplayed(), "Заказ не был успешно оформлен");
    }

    private void fillOrderForm(String name, String surname, String address, String metro,
                               String phone, String date, String rentalPeriod,
                               String color, String comment) {
        orderPage.fillFirstForm(name, surname, address, metro, phone);
        orderPage.fillSecondForm(date, rentalPeriod, color, comment);
        orderPage.confirmOrder();
    }

    private static Stream<Arguments> provideOrderData() {
        return Stream.of(
                Arguments.of(
                        "Иван", "Иванов", "Москва, ул. Ленина, д.1", "Черкизовская",
                        "89111234567", "25.12.2024", "сутки", "black", "Позвоните за час"
                ),
                Arguments.of(
                        "Петр", "Петров", "Санкт-Петербург, Невский пр., д.10", "Лубянка",
                        "89217654321", "26.12.2024", "двое суток", "grey", "Оставьте у двери"
                )
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}