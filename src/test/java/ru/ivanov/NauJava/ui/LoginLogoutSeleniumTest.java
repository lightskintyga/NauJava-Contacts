package ru.ivanov.NauJava.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LoginLogoutSeleniumTest {

    private WebDriver driver;
    private String baseUrl = "http://localhost:8080";

    @BeforeAll
    void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1200, 800));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    void loginAndLogout_shouldWork() {
        driver.get(baseUrl + "/login");

        WebElement user = driver.findElement(By.name("username"));
        WebElement pass = driver.findElement(By.name("password"));

        user.sendKeys("admin");
        pass.sendKeys("admin");

        pass.submit();

        try { Thread.sleep(800); } catch (InterruptedException ignored) {}

        assertTrue(driver.getCurrentUrl().contains("/web/contacts/list") ||
                        driver.getPageSource().toLowerCase().contains("contact list"),
                "Expected to be on contacts list after login");

        try {
            WebElement logoutForm = driver.findElement(By.cssSelector("form[action='/logout'], form[action='~/logout']"));
            logoutForm.submit();
        } catch (NoSuchElementException e) {
            // fallback: navigate to /logout endpoint
            driver.get(baseUrl + "/logout");
        }

        try { Thread.sleep(500); } catch (InterruptedException ignored) {}

        assertTrue(driver.getCurrentUrl().contains("/login") || driver.getPageSource().toLowerCase().contains("вход в систему"),
                "Expected to be on login page after logout");
    }
}
