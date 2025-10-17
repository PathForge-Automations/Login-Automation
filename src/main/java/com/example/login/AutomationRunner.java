package com.example.login;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Simple, runnable main program:
 * - Launches Chrome using WebDriverManager (no manual driver setup)
 * - Opens demo login page
 * - Fills credentials and submits
 * - Verifies success text and prints result
 */
public class AutomationRunner {

    public static void main(String[] args) throws InterruptedException {
        // Setup ChromeDriver automatically (downloads matching driver for your Chrome)
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Optional: run headless (without opening window) – uncomment if needed
        // options.addArguments("--headless=new");

        WebDriver driver = new ChromeDriver(options);

        try {
            // 1) Open the login page
            String url = "https://practicetestautomation.com/practice-test-login/";
            System.out.println("Opening: " + url);
            driver.get(url);

            // 2) Fill username & password
            WebElement username = driver.findElement(By.id("username"));
            WebElement password = driver.findElement(By.id("password"));
            username.sendKeys("student");
            password.sendKeys("Password123");

            // 3) Click Login
            WebElement loginBtn = driver.findElement(By.id("submit"));
            loginBtn.click();

            // 4) (optional) small wait for navigation/DOM
            Thread.sleep(1500);

            // 5) Verify result text
            boolean ok = driver.getPageSource().contains("Logged In Successfully");

            if (ok) {
                System.out.println("✅ Login successful!");
            } else {
                System.out.println("❌ Login failed!");
            }
        } finally {
            // Always close the browser
            driver.quit();
        }
    }
}
