package page.objects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage {

    private WebDriver driver;

    private WebDriverWait wait;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By nameField = By.xpath("//label[normalize-space(text())='Имя']/parent::div//input");
    private final By emailField = By.xpath("//label[normalize-space(text())='Email']/parent::div//input");
    private final By passwordField = By.xpath("//label[normalize-space(text())='Пароль']/parent::div//input");
    private final By signUpButton = By.xpath("//button[normalize-space(text())='Зарегистрироваться']");
    private final By enterButton = By.xpath("//a[@href='/login']");
    private final By incorrectPasswordWarning = By.cssSelector(".input__error.text_type_main-default");


    @Step("Заполнить поле 'Имя' в форме регистрации")
    public void setNameField(String name) {
        WebElement nameFieldElement = driver.findElement(nameField);
        nameFieldElement.sendKeys(name);
    }

    @Step("Заполнить поле 'Email' в форме регистрации")
    public void setEmailField(String email) {
        WebElement emailFieldElement = driver.findElement(emailField);
        emailFieldElement.sendKeys(email);
    }

    @Step("Заполнить поле 'Пароль' в форме регистрации")
    public void setPasswordField(String password) {
        WebElement passwordFieldElement = driver.findElement(passwordField);
        passwordFieldElement.sendKeys(password);
    }


    @Step("Заполнить поле 'Пароль' некорректными данными")
    public void setInIncorrectPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordField)).sendKeys(password);
    }

    @Step("Кликнуть по кнопке 'Зарегистрироваться'")
    public void clickSignUpButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpButton)).click();
    }

    @Step("Кликнуть по кнопке 'Войти' в форме регистрации")
    public void clickEnterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(enterButton)).click();
    }

    @Step("Получить текст ошибки при некорректном вводе пароля")
    public String getPasswordErrorText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incorrectPasswordWarning))
                .getText();
    }

}
