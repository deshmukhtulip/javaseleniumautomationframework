package com.automation.tests.utils;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtils {

    private WebDriver driver;

    public ElementUtils(WebDriver driver) {
        this.driver = driver;
    }

    // Click element
    public void click(By locator) {
        waitForElementClickable(locator).click();
    }

    // Enter text
    public void sendKeys(By locator, String text) {
        waitForElementPresent(locator).clear();
        waitForElementPresent(locator).sendKeys(text);
    }

    // Get element text
    public String getText(By locator) {
        return waitForElementPresent(locator).getText();
    }

    // Get attribute
    public String getAttribute(By locator, String attribute) {
        return waitForElementPresent(locator).getAttribute(attribute);
    }

    // Check element displayed
    public boolean isDisplayed(By locator) {
        return waitForElementPresent(locator).isDisplayed();
    }

    // Get multiple elements
    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    // Wait until element is visible
    public WebElement waitForElementVisible(By locator) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Wait until element is clickable
    public WebElement waitForElementClickable(By locator) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Wait until element is present
    public WebElement waitForElementPresent(By locator) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );
    }

    // Wait until URL contains expected text
    public boolean waitForUrlContains(String expectedUrl) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.urlContains(expectedUrl)
        );
    }

    // Select dropdown by visible text
    public void selectByVisibleText(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(text);
    }

    // Select dropdown by value
    public void selectByValue(By locator, String value) {
        WebElement element = waitForElementVisible(locator);
        Select dropdown = new Select(element);
        dropdown.selectByValue(value);
    }

    // Select dropdown by index
    public void selectByIndex(By locator, int index) {
        WebElement element = waitForElementVisible(locator);
        Select dropdown = new Select(element);
        dropdown.selectByIndex(index);
    }

    // Select checkbox if not already selected
    public void selectCheckbox(By locator) {
        WebElement element = waitForElementClickable(locator);
        if (!element.isSelected()) {
            element.click();
        }
    }

    // Deselect checkbox if already selected
    public void deselectCheckbox(By locator) {
        WebElement element = waitForElementClickable(locator);
        if (element.isSelected()) {
            element.click();
        }
    }

    // Check checkbox status
    public boolean isCheckboxSelected(By locator) {
        return driver.findElement(locator).isSelected();
    }

    // Select radio button
    public void selectRadioButton(By locator) {
        WebElement element = waitForElementClickable(locator);
        if (!element.isSelected()) {
            element.click();
        }
    }

    // Verify radio button selection
    public boolean isRadioButtonSelected(By locator) {
        return driver.findElement(locator).isSelected();
    }

    // Accept alert
    public void acceptAlert() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );
        alert.accept();
    }

    // Dismiss alert
    public void dismissAlert() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );
        alert.dismiss();
    }

    // Get alert text
    public String getAlertText() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );
        return alert.getText();
    }

    // Enter text into alert prompt
    public void sendTextToAlert(String text) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );
        alert.sendKeys(text);
    }

    // Get current window handle
    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    // Get all window handles
    public Set<String> getAllWindowHandles() {
        return driver.getWindowHandles();
    }

    // Switch to another window using its handle
    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    // Switch to the first window other than the current one
    public void switchToNewWindow() {
        String currentWindow = driver.getWindowHandle();
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(d -> d.getWindowHandles().size() > 1);

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(currentWindow)) {
                driver.switchTo().window(handle);
                return;
            }
        }

        throw new IllegalStateException("New window not found");
    }

    // Close current window and switch back to parent
    public void closeCurrentWindowAndSwitchToParent(String parentWindow) {
        driver.close();
        driver.switchTo().window(parentWindow);
    }

    // Switch to iframe using index
    public void switchToFrame(int index) {
        driver.switchTo().frame(index);
    }

    // Switch to iframe using name or ID
    public void switchToFrame(String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }

    // Switch to iframe using WebElement
    public void switchToFrame(By locator) {
        WebElement frame = waitForElementPresent(locator);
        driver.switchTo().frame(frame);
    }

    // Return to parent frame
    public void switchToParentFrame() {
        driver.switchTo().parentFrame();
    }

    // Return to main page
    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // Mouse hover
    public void mouseHover(By locator) {
        WebElement element = waitForElementVisible(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    // Right click
    public void rightClick(By locator) {
        WebElement element = waitForElementVisible(locator);
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

    // Double click
    public void doubleClick(By locator) {
        WebElement element = waitForElementClickable(locator);
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

    // Drag and drop
    public void dragAndDrop(By source, By target) {
        WebElement sourceElement = waitForElementVisible(source);
        WebElement targetElement = waitForElementVisible(target);
        Actions actions = new Actions(driver);
        actions.dragAndDrop(sourceElement, targetElement).perform();
    }

    // Move mouse to element and click
    public void moveToElementAndClick(By locator) {
        WebElement element = waitForElementClickable(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).click().perform();
    }

    // Press Enter
    public void pressEnter(By locator) {
        WebElement element = waitForElementVisible(locator);
        element.sendKeys(Keys.ENTER);
    }

    // Press Tab
    public void pressTab(By locator) {
        WebElement element = waitForElementVisible(locator);
        element.sendKeys(Keys.TAB);
    }

    // Select all text
    public void selectAll(By locator) {
        WebElement element = waitForElementVisible(locator);
        element.sendKeys(Keys.CONTROL, "a");
    }

    // Clear text using keyboard
    public void clearUsingKeyboard(By locator) {
        WebElement element = waitForElementVisible(locator);
        element.sendKeys(Keys.CONTROL, "a", Keys.BACK_SPACE);
    }

    // Press Escape
    public void pressEscape(By locator) {
        WebElement element = waitForElementVisible(locator);
        element.sendKeys(Keys.ESCAPE);
    }
}
