import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.junit.Assert.*;

public class ConstructorTest extends BaseTest {


    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("По клику на раздел 'Булки' происходит активация раздела - в конструкторе подсвечивается соответствующий блок")
    public void switchToBunsSection() {
        mainPage.clickSaucesSection();
        mainPage.clickBunsSection();
        mainPage.waitForActiveSection("Булки");
        assertEquals("Булки", mainPage.getActiveSection());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("По клику на раздел 'Соусы' происходит активация раздела - в конструкторе подсвечивается соответствующий блок")
    public void switchToSaucesSection() {
        mainPage.clickSaucesSection();
        assertEquals("Соусы", mainPage.getActiveSection());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("По клику на раздел 'Начинки' происходит активация раздела - в конструкторе подсвечивается соответствующий блок")
    public void switchToStuffSection() {
        mainPage.clickStuffSection();
        assertEquals("Начинки", mainPage.getActiveSection());
    }

}


