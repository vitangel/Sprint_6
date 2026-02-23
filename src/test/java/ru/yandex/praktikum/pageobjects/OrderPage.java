package ru.yandex.praktikum.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    // Поле "Имя"
    private By nameField = By.xpath(".//input[@placeholder='* Имя']");
    // Поле "Фамилия"
    private By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    // Поле "Адрес"
    private By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // Поле "Станция метро"
    private By metroField = By.className("select-search__input");
    // Поле "Телефон"
    private By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка "Далее"
    private By nextButton = By.xpath(".//button[text()='Далее']");
    // Поле "Когда привезти самокат"
    private By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Выпадающий список "Срок аренды"
    private By rentalPeriodDropdown = By.className("Dropdown-placeholder");
    private By rentalPeriodOption(String period) {
        return By.xpath(".//div[@class='Dropdown-option' and text()='" + period + "']");
    }
    // Чекбокс "чёрный жемчуг"
    private By blackCheckbox = By.id("black");
    // Чекбокс "серая безысходность"
    private By greyCheckbox = By.id("grey");
    // Поле "Комментарий для курьера"
    private By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // Кнопка "Заказать" (на второй форме)
    private By orderButton = By.xpath("//*[@id='root']/div/div[2]/div[3]/button[2]");
    // Кнопка "Да" в окне подтверждения заказа
    private By confirmButton = By.xpath(".//button[text()='Да']");
    // Заголовок модального окна об успешном заказе
    private By successMessage = By.className("Order_ModalHeader__3FDaJ");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void setSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    public void setAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    public void setMetro(String metroStation) {
        driver.findElement(metroField).click();
        driver.findElement(metroField).sendKeys(metroStation);

        By dropdownContainer = By.className("select-search__select");
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(dropdownContainer));

        String optionXpath = String.format("//button[contains(@class,'Order_SelectOption') and .//div[contains(@class,'Order_Text') and text()='%s']]", metroStation);
        By stationOption = By.xpath(optionXpath);

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(stationOption)).click();
    }

    public void setPhone(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    public void fillFirstForm(String name, String surname, String address, String metro, String phone) {
        setName(name);
        setSurname(surname);
        setAddress(address);
        setMetro(metro);
        setPhone(phone);
        clickNext();
    }

    public void setDate(String date) {
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(dateField).sendKeys(Keys.ENTER);
    }

    public void selectRentalPeriod(String period) {
        driver.findElement(rentalPeriodDropdown).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(rentalPeriodOption(period))).click();
    }

    public void setColor(String color) {
        if ("black".equalsIgnoreCase(color)) {
            driver.findElement(blackCheckbox).click();
        } else if ("grey".equalsIgnoreCase(color)) {
            driver.findElement(greyCheckbox).click();
        }
    }

    public void setComment(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(orderButton)).click();
    }

    public void fillSecondForm(String date, String rentalPeriod, String color, String comment) {
        setDate(date);
        selectRentalPeriod(rentalPeriod);
        setColor(color);
        setComment(comment);
        clickOrderButton();
    }

    public void confirmOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    public boolean isOrderSuccessDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}