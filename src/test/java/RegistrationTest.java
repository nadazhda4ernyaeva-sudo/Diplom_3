import api.UserApiClient;
import config.WebDriverFactory;
import io.qameta.allure.junit4.DisplayName;
import model.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.RegisterPage;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class RegistrationTest {

    private WebDriver driver;
    private UserApiClient userApiClient;
    private String email;
    private String password;
    private String name;

    @Before
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        driver.get("https://stellarburgers.education-services.ru/");
        userApiClient = new UserApiClient();

        email = "ui_reg_" + UUID.randomUUID() + "@yandex.ru";
        password = "ValidPass123";
        name = "SpaceTester";
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        // Удаляем созданного пользователя через API, если он успел зарегистрироваться
        try {
            String token = io.restassured.RestAssured.given()
                    .baseUri("https://stellarburgers.education-services.ru/")
                    .contentType(io.restassured.http.ContentType.JSON)
                    .body(new User(email, password))
                    .post("/api/auth/login")
                    .then()
                    .extract()
                    .path("accessToken");
            userApiClient.delete(token);
        } catch (Exception ignored) {
        }
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    public void successfulRegistrationRedirectsToLoginPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(name, email, password);

        assertTrue("После успешной регистрации должна открыться форма входа",
                loginPage.isLoginButtonDisplayed());
    }

    @Test
    @DisplayName("Ошибка при вводе некорректного пароля (меньше 6 символов)")
    public void registrationWithShortPasswordShowsError() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(name, email, "12345");

        assertTrue("Должно отображаться сообщение «Некорректный пароль»",
                registerPage.isPasswordErrorDisplayed());
    }
}
