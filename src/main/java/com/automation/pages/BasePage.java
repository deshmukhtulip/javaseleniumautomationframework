
package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;

import org.openqa.selenium.support.ui.Select;

import com.automation.utils.WaitUtils;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    // Click element
    public void click(By locator) {

        WaitUtils.waitForClickable(driver, locator).click();
    }

    // Enter text
    public void sendKeys(By locator, String text) {

        WebElement element =
                WaitUtils.waitForVisibility(driver, locator);

        element.clear();
        element.sendKeys(text);
    }

    // Get element text
    public String getText(By locator) {

        return WaitUtils.waitForVisibility(
                driver, locator).getText();
    }

    // Verify element is displayed
    public boolean isDisplayed(By locator) {

        try {

            return WaitUtils.waitForVisibility(
                    driver, locator).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    // Clear text field
    public void clear(By locator) {

        WaitUtils.waitForVisibility(
                driver, locator).clear();
    }

    // Get attribute value
    public String getAttribute(
            By locator, String attribute) {

        return WaitUtils.waitForVisibility(
                driver, locator).getAttribute(attribute);
    }

    // Select dropdown by visible text
    public void selectDropdown(
            By locator, String visibleText) {

        WebElement element =
                WaitUtils.waitForVisibility(driver, locator);

        Select select = new Select(element);

        select.selectByVisibleText(visibleText);
    }

    // Scroll to element
    public void scrollToElement(By locator) {

        WebElement element =
                WaitUtils.waitForPresence(driver, locator);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);",
                element
        );
    }

    // Press keyboard key
    public void pressKey(By locator, Keys key) {

        WaitUtils.waitForVisibility(
                driver, locator).sendKeys(key);
    }

    // Navigate to URL
    public void navigateTo(String url) {

        driver.get(url);
    }

    // Get page title
    public String getPageTitle() {

        return driver.getTitle();
    }

    // Get current URL
    public String getCurrentUrl() {

        return driver.getCurrentUrl();
    }

    // Browser back
    public void navigateBack() {

        driver.navigate().back();
    }

    // Browser refresh
    public void refreshPage() {

        driver.navigate().refresh();
    }
}
