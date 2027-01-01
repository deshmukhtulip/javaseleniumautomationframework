
package com.automation.pages;

import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public String getApplicationTitle() {
        return getPageTitle();
    }

    public String getApplicationUrl() {
        return getCurrentUrl();
    }

    public void refreshApplication() {
        refreshPage();
    }

}