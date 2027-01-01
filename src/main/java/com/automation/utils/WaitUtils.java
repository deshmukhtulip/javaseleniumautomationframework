
package com.automation.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.config.ConfigReader;

public final class WaitUtils {

    private WaitUtils() {
        // Prevent object creation
    }

    // Wait until element is visible
    public static WebElement waitForVisibility(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty("explicitWait")
                )
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Wait until element is clickable
    public static WebElement waitForClickable(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty("explicitWait")
                )
        );

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Wait until element is present
    public static WebElement waitForPresence(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty("explicitWait")
                )
        );

        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );
    }

    // Wait until element disappears
    public static boolean waitForInvisibility(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty("explicitWait")
                )
        );

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }
}
