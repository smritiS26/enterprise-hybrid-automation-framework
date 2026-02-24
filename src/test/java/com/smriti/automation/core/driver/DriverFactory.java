package com.smriti.automation.core.driver;

import com.smriti.automation.core.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver(String browserFromTestNG) {

        String browser;

        if (browserFromTestNG == null || browserFromTestNG.isEmpty()) {
            browser = ConfigReader.get("browser");
        } else {
            browser = browserFromTestNG;
        }

        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));

        WebDriver webDriver = null;

        switch (browser.toLowerCase()) {

            case "chrome":
                ChromeOptions options = new ChromeOptions();

                if (headless) {
                    options.addArguments("--headless=new");
                }

                options.addArguments("--start-maximized");
                webDriver = new ChromeDriver(options);
                break;

            case "edge":
                webDriver = new EdgeDriver();
                webDriver.manage().window().maximize();
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.set(webDriver);

        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}