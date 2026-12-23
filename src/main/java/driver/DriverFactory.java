package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class DriverFactory {

    private WebDriver driver;

    private static final String YANDEX_DRIVER_PATH = "src/test/resources/yandexdriver.exe";
    private static final String YANDEX_BROWSER_PATH = "C:/Users/tu080/AppData/Local/Yandex/YandexBrowser/Application/browser.exe";

    public WebDriver getDriver() {
        if (driver == null) {
            initDriver();
        }
        return driver;
    }

    private void initDriver() {
        String browser = System.getProperty("browser");

        if ("yandex".equals(browser)) {
            startYandex();
        } else {
            startChrome();
        }
    }

    private void startChrome() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    private void startYandex() {
        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(new File(YANDEX_DRIVER_PATH))
                .usingAnyFreePort()
                .build();

        ChromeOptions options = new ChromeOptions();
        options.setBinary(YANDEX_BROWSER_PATH);
        driver = new ChromeDriver(service, options);
        driver.manage().window().maximize();
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}