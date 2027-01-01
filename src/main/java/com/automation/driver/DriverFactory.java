
package com.automation.driver;

import com.automation.config.ConfigReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public final class DriverFactory {

    private static final Logger logger =
            LogManager.getLogger(DriverFactory.class);

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    private DriverFactory() {
        // Prevent object creation
    }

    // Initialize browser
    public static void initDriver() {
        logger.info("Starting browser initialization");

        String browser = ConfigReader.getProperty("browser");

        boolean headless =
                ConfigReader.getBooleanProperty("headless");

        WebDriver webDriver;

        switch (browser.toLowerCase()) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }

                chromeOptions.addArguments("--disable-notifications");

                webDriver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":

                FirefoxOptions firefoxOptions = new FirefoxOptions();

                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }

                webDriver = new FirefoxDriver(firefoxOptions);
                break;

            case "edge":

                EdgeOptions edgeOptions = new EdgeOptions();

                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                }

                edgeOptions.addArguments("--disable-notifications");

                webDriver = new EdgeDriver(edgeOptions);
                break;

            default:
                logger.error("Unsupported browser: {}", browser);
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }

        webDriver.manage().window().maximize();

        driver.set(webDriver);
        logger.info("Browser initialized successfully");
    }

    // Get current browser instance
    public static WebDriver getDriver() {

        WebDriver currentDriver = driver.get();

        if (currentDriver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. "
                    + "Call initDriver() first.");
        }

        return currentDriver;
    }

    // Close browser
    public static void quitDriver() {

        WebDriver currentDriver = driver.get();

        if (currentDriver != null) {

            try {
                currentDriver.quit();
            } finally {
                driver.remove();
            }
        }
    }

}
