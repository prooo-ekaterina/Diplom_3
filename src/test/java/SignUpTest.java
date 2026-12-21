import io.qameta.allure.junit4.DisplayName;
import jdk.jfr.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.objects.*;

import static org.junit.Assert.*;

import java.time.Duration;

import static data.TestData.*;

public class SignUpTest extends BaseTest {

    private SignUpPage signUpPage;
    private LoginPage loginPage;
    private ProfilePage profilePage;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        loginPage = new LoginPage(driver);
        signUpPage = new SignUpPage(driver);
        profilePage = new ProfilePage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        driverFactory.quitDriver();
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Пользователь может зарегистрироваться при заполнении всех обязательных полей: 'Имя', 'Email', 'Пароль'")
    public void successfulSignUp() {
        mainPage.openWebsite();
        mainPage.clickProfileButton();
        loginPage.scrollToSignUpButton();
        loginPage.clickSignUpLoginButton();
        signUpPage.setNameField(NAME);
        signUpPage.setEmailField(EMAIL);
        signUpPage.setPasswordField(PASSWORD);
        signUpPage.clickSignUpButton();
        wait.until(ExpectedConditions.urlContains("/login"));
        wait.until(ExpectedConditions.elementToBeClickable(loginPage.getEmailLoginLocator()));
        loginPage.setEmailLoginField(EMAIL);
        loginPage.setPasswordLoginField(PASSWORD);
        wait.until(ExpectedConditions.elementToBeClickable(loginPage.getEnterButtonLocator()));
        loginPage.clickEnterLoginButton();
        mainPage.clickProfileButton();
        assertEquals("Email на странице профиля совпадает с email при регистрации",
                EMAIL, profilePage.getLoginValue());

    }


    @Test
    @DisplayName("Ошибка регистрация пользователя при вводе некорректного пароля")
    @Description("Пользователь не может зарегистрироваться при заполнении поля 'Пароль' менее, чем 6 символами")
    public void failedSignUpWithIncorrectShortPassword() {
        mainPage.openWebsite();
        mainPage.clickProfileButton();
        loginPage.scrollToSignUpButton();
        loginPage.clickSignUpLoginButton();
        signUpPage.setNameField(NAME);
        signUpPage.setEmailField(EMAIL);
        signUpPage.setInIncorrectPassword(INCORRECT_SHORT_PASSWORD);
        signUpPage.clickSignUpButton();
        assertEquals("Некорректный пароль", signUpPage.getPasswordErrorText());
    }
}
