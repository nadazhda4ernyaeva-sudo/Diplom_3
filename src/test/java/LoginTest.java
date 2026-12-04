import api.UserApiClient;
import config.WebDriverFactory;
import io.qameta.allure.junit4.DisplayName;
import model.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pageobject.ForgotPasswordPage;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.RegisterPage;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private UserApiClient userApiClient;
    private User testUser;
    private String accessToken;

    @Before
    public void setUp() {
        userApiClient = new UserApiClient();
        String uniqueEmail = "ui_login_" + UUID.randomUUID() + "@yandex.ru";
        testUser = new User(uniqueEmail, "StrongPass123", "GalacticUser");

        // Создаём пользователя через API перед тестом
        accessToken = userApiClient.register(testUser)
                .extract()
                .path("accessToken");

        driver = WebDriverFactory.createDriver();
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        userApiClient.delete(accessToken);
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной странице")
    public void loginViaMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isCreateOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный Кабинет» в шапке")
    public void loginViaPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isCreateOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через ссылку «Войти» в форме регистрации")
    public void loginViaRegisterFormLink() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginLink();

        loginPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isCreateOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через ссылку «Войти» в форме восстановления пароля")
    public void loginViaForgotPasswordFormLink() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickForgotPasswordLink();

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();

        loginPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isCreateOrderButtonDisplayed());
    }
}
