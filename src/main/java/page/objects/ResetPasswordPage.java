package page.objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ResetPasswordPage {

    private WebDriver driver;

    private WebDriverWait wait;

    public ResetPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By enterResetPasswordButton = By.cssSelector("a[href='/login']");

    public void clickEnterResetPasswordButton() {
        wait.until(ExpectedConditions.elementToBeClickable(enterResetPasswordButton)).click();
    }

}
