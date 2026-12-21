package page.objects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By emailLoginField = By.xpath("//div[contains(@class, 'input') and contains(@class, 'input_type_text')]//input[@name='name']");
    private final By passwordLoginField = By.xpath(".//input[@type='password']");
    private final By enterLoginButton = By.xpath("//button[normalize-space(text())='Войти']");
    private final By signUpLoginButton = By.xpath("//a[@href='/register']");
    private final By resetPasswordButton = By.cssSelector("a[href='/forgot-password']");


    @Step("Заполнить поле 'Email' в форме регистрации")
    public void setEmailLoginField(String email) {
        WebElement emailLoginFieldElement = driver.findElement(emailLoginField);
        emailLoginFieldElement.sendKeys(email);
        System.out.println("В поле написано: '" + emailLoginFieldElement.getAttribute("value") + "'");
    }

    @Step("Заполнить поле 'Пароль' в форме регистрации")
    public void setPasswordLoginField(String password) {
        wait.until(ExpectedConditions.urlContains("/login"));
        WebElement passwordLoginFieldElement = driver.findElement(passwordLoginField);
        passwordLoginFieldElement.sendKeys(password);
        System.out.println("Пароль в поле: '" + driver.findElement(passwordLoginField).getDomProperty("value") + "'");
    }


    @Step("Кликнуть по кнопке 'Войти' в форме авторизации")
    public void clickEnterLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(enterLoginButton)).click();
    }

    @Step("Кликнуть по кнопке 'Зарегистрироваться' в форме авторизации")
    public void clickSignUpLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpLoginButton)).click();
    }

    @Step("Кликнуть по кнопке 'Восстановить пароль' в форме авторизации")
    public void clickResetPasswordButton() {
        wait.until(ExpectedConditions.elementToBeClickable(resetPasswordButton)).click();
    }


    @Step("Прокрутить вниз до видимости кнопки 'Зарегистрироваться'")
    public void scrollToSignUpButton() {
        WebElement signUpLoginButtonElement = wait.until(ExpectedConditions.presenceOfElementLocated(signUpLoginButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", signUpLoginButtonElement);
    }


    @Step("Получить локатор поля 'Email'")
    public By getEmailLoginLocator() {
        return emailLoginField;
    }

    @Step("Получить локатор кнопки 'Войти'")
    public By getEnterButtonLocator() {
        return enterLoginButton;
    }

}

