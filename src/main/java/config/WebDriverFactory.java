package config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class WebDriverFactory {

    public static final String BASE_URL = "https://stellarburgers.education-services.ru/";

    public static WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        WebDriver driver;

        if ("yandex".equals(browser)) {
            File yandexDriver = new File("yandexdriver.exe");
            System.setProperty("webdriver.chrome.driver", yandexDriver.getAbsolutePath());

            ChromeOptions options = new ChromeOptions();
            String userHome = System.getProperty("user.home");
            options.setBinary(userHome + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
            options.addArguments("--remote-allow-origins=*");

            driver = new ChromeDriver(options);
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");

            driver = new ChromeDriver(options);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }
}
