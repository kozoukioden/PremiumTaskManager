package com.example.taskmanager;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskE2ETest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @BeforeAll
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testCreateAndVerifyTask() {
        driver.get("http://localhost:" + port);

        // Click Add Task
        WebElement addTaskBtn = driver.findElement(By.linkText("+ Yeni Görev Ekle"));
        addTaskBtn.click();

        // Fill Form
        WebElement titleInput = driver.findElement(By.name("title"));
        titleInput.sendKeys("E2E Test Görevi");

        WebElement descInput = driver.findElement(By.name("description"));
        descInput.sendKeys("Bu görev Selenium ile oluşturuldu.");

        WebElement submitBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        submitBtn.click();

        // Verify Redirection and Content
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("E2E Test Görevi"));
        assertTrue(pageSource.contains("Bu görev Selenium ile oluşturuldu."));
    }
}
