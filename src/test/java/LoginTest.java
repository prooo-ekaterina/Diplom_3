import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import model.UserModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import page.objects.*;

import static org.junit.Assert.*;

import static data.TestData.*;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.UserSteps.createUser;
import static steps.UserSteps.deleteUser;

public class LoginTest extends BaseTest {

    private SignUpPage signUpPage;
    private LoginPage loginPage;
    private ProfilePage profilePage;
    private ResetPasswordPage resetPasswordPage;

    protected String accessToken;

    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";
        UserModel user = new UserModel(NAME, EMAIL, PASSWORD);
        accessToken = createUser(user)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()))
                .extract()
                .path("accessToken");

        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);
        signUpPage = new SignUpPage(driver);
        resetPasswordPage = new ResetPasswordPage(driver);

    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            deleteUser(accessToken);
            accessToken = null;
        }
        if (driverFactory != null) {
            driverFactory.quitDriver();
        }
    }

    @Test
    @DisplayName("Успешная авторизация по кнопке 'Войти в аккаунт'")
    @Description("Успешный вход в аккаунт через кнопку 'Войти в аккаунт' на главной странице")
    public void loginSignInButton() {
        mainPage.clickSignInButton();
        loginPage.setEmailLoginField(EMAIL);
        loginPage.setPasswordLoginField(PASSWORD);
        loginPage.clickEnterLoginButton();
        mainPage.clickProfileButton();
        assertEquals("Email на странице профиля совпадает с email при входе",
                EMAIL, profilePage.getLoginValue());
    }

    @Test
    @DisplayName("Успешная авторизация по кнопке 'Личный кабинет'")
    @Description("Успешный вход в аккаунт через кнопку 'Личный кабинет' на главной входе")
    public void loginProfileButton() {
        mainPage.clickProfileButton();
        loginPage.setEmailLoginField(EMAIL);
        loginPage.setPasswordLoginField(PASSWORD);
        loginPage.clickEnterLoginButton();
        mainPage.clickProfileButton();
        assertEquals("Email на странице профиля совпадает с email при входе",
                EMAIL, profilePage.getLoginValue());
    }

    @Test
    @DisplayName("Успешная авторизация по кнопке 'Войти'")
    @Description("Успешный вход в аккаунт через кнопку 'Войти' в форме входе")
    public void loginSignUpFormEnter() {
        mainPage.clickProfileButton();
        loginPage.clickSignUpLoginButton();
        signUpPage.clickEnterButton();
        loginPage.setEmailLoginField(EMAIL);
        loginPage.setPasswordLoginField(PASSWORD);
        loginPage.clickEnterLoginButton();
        mainPage.clickProfileButton();
        assertEquals("Email на странице профиля совпадает с email при регистрации",
                EMAIL, profilePage.getLoginValue());
    }


    @Test
    @DisplayName("Успешная авторизация по кнопке 'Войти' в форме восстановления пароля")
    @Description("Успешный вход в аккаунт через кнопку 'Войти' в форме восстановления пароля")
    public void loginResetPasswordFormEnter() {
        mainPage.clickProfileButton();
        loginPage.clickResetPasswordButton();
        resetPasswordPage.clickEnterResetPasswordButton();
        loginPage.setEmailLoginField(EMAIL);
        loginPage.setPasswordLoginField(PASSWORD);
        loginPage.clickEnterLoginButton();
        mainPage.clickProfileButton();
        assertEquals("Email на странице профиля совпадает с email при регистрации",
                EMAIL, profilePage.getLoginValue());
    }

}
