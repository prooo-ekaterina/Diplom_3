package page.objects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By loginField = By.name("name");


    @Step("Получить email из поля 'Логин'")
    public String getLoginValue() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginField));
        wait.until(d -> {
            String val = d.findElement(loginField).getAttribute("value");
            return val != null && !val.isEmpty();
        });
        return driver.findElement(loginField).getAttribute("value").trim();
    }

}
