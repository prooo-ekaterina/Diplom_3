package page.objects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static data.TestData.*;

public class MainPage {
    private WebDriver driver;

    private WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By profileButton = By.cssSelector("a[href='/account']");
    private final By signInButton = By.xpath("//button[normalize-space(text())='Войти в аккаунт']");
    private final By saucesSection = By.xpath("//span[normalize-space(text())='Соусы']");
    private final By bunsSection = By.xpath("//span[normalize-space(text())='Булки']");
    private final By stuffSection = By.xpath("//span[normalize-space(text())='Начинки']");
    private final By activeSection = By.xpath("//div[contains(@class, 'tab_tab_type_current')]/span");

    @Step("Открыть главную страницу")
    public void openWebsite() {
        driver.get(BASE_URL);
    }

    @Step("Кликнуть по кнопке 'Личный Кабинет'")
    public void clickProfileButton() {
        wait.until(ExpectedConditions.elementToBeClickable(profileButton)).click();
    }

    @Step("Кликнуть по кнопке 'Войти в аккаунт'")
    public void clickSignInButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    @Step("Кликнуть по разделу 'Соусы'")
    public void clickSaucesSection() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesSection)).click();
    }

    @Step("Кликнуть по разделу 'Булки'")
    public void clickBunsSection() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsSection)).click();
    }

    @Step("Кликнуть по разделу 'Начинки'")
    public void clickStuffSection() {
        wait.until(ExpectedConditions.elementToBeClickable(stuffSection)).click();
    }

    @Step("Получить название активного раздела")
    public String getActiveSection() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeSection)).getText();
    }

    @Step("Подождать активации раздела")
    public void waitForActiveSection(String sectionName) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.textToBe(activeSection, sectionName));
    }

}
