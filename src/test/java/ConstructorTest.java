import config.WebDriverFactory;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pageobject.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest {

    private WebDriver driver;
    private MainPage mainPage;

    @Before
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Переход к разделу «Соусы» в конструкторе")
    public void switchToSaucesSection() {
        mainPage.clickSaucesTab();
        assertTrue("Вкладка «Соусы» должна стать активной", mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки» в конструкторе")
    public void switchToFillingsSection() {
        mainPage.clickFillingsTab();
        assertTrue("Вкладка «Начинки» должна стать активной", mainPage.isFillingsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Булки» в конструкторе")
    public void switchToBunsSection() {
        // Сначала переключаемся на «Соусы», так как «Булки» выбраны по умолчанию
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();
        assertTrue("Вкладка «Булки» должна стать активной", mainPage.isBunsTabActive());
    }
}
