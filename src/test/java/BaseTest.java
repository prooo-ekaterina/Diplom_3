import driver.DriverFactory;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import page.objects.MainPage;

public class BaseTest {

    protected WebDriver driver;
    protected DriverFactory driverFactory;
    protected MainPage mainPage;

    @Before
    public void baseSetUp() {
        driverFactory = new DriverFactory();
        driver = driverFactory.getDriver();
        mainPage = new MainPage(driver);

        mainPage.openWebsite();
    }

    @After
    public void baseTearDown() {
        driverFactory.quitDriver();
    }
}
