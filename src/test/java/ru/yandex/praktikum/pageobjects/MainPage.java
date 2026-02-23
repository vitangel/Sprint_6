package ru.yandex.praktikum.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    // Список вопросов
    private By questionLocator(int index) {
        return By.id("accordion__heading-" + index);
    }
    // Соответствующий ответ
    private By answerLocator(int index) {
        return By.id("accordion__panel-" + index);
    }
    // Верхняя кнопка «Заказать» (в шапке страницы)
    private By topOrderButton = By.className("Button_Button__ra12g");
    // Нижняя кнопка «Заказать» (внизу)
    private By bottomOrderButton = By.cssSelector(".Button_Button__ra12g.Button_UltraBig__UU3Lp");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickQuestion(int index) {
        driver.findElement(questionLocator(index)).click();
    }
    public void acceptCookies() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            By cookieButton = By.xpath(".//button[contains(text(),'да все привыкли')]");
            wait.until(ExpectedConditions.elementToBeClickable(cookieButton)).click();
        } catch (Exception e) {
        }
    }

    public String getAnswerText(int index) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator(index)));
        return driver.findElement(answerLocator(index)).getText();
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        driver.findElement(bottomOrderButton).click();
    }
}