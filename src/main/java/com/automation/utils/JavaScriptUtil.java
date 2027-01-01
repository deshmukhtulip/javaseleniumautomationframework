
package com.automation.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtil {

    private JavascriptExecutor js;

    public JavaScriptUtil(WebDriver driver) {
        this.js = (JavascriptExecutor) driver;
    }

    // Click using JavaScript
    public void clickElement(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    // Enter text using JavaScript
    public void enterText(WebElement element, String text) {
        js.executeScript(
            "arguments[0].value=arguments[1];",
            element, text
        );
    }

    // Scroll to an element
    public void scrollToElement(WebElement element) {
        js.executeScript(
            "arguments[0].scrollIntoView(true);",
            element
        );
    }

    // Scroll down
    public void scrollDown() {
        js.executeScript("window.scrollBy(0,500);");
    }

    // Scroll up
    public void scrollUp() {
        js.executeScript("window.scrollBy(0,-500);");
    }

    // Refresh page
    public void refreshPage() {
        js.executeScript("location.reload();");
    }

    // Get page title
    public String getPageTitle() {
        return js.executeScript(
            "return document.title;"
        ).toString();
    }

    // Highlight element
    public void highlightElement(WebElement element) {
        js.executeScript(
            "arguments[0].style.border='3px solid red';",
            element
        );
    }
}
