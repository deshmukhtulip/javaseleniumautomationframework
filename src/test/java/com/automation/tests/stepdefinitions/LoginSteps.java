
package com.automation.tests.stepdefinitions;

import com.automation.driver.DriverFactory;
import com.automation.pages.LoginPage;
import com.automation.tests.utils.LoggerUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private String actualTitle;
    private String actualUrl;

    private static final Logger logger =
            LoggerUtils.getLogger(LoginSteps.class);

    // Given: Application is open
    @Given("the application is open")
    public void applicationIsOpen() {

        driver = DriverFactory.getDriver();

        Assert.assertNotNull(
            driver,
            "WebDriver is not initialized"
        );

        loginPage = new LoginPage(driver);

        logger.info("Application is open");
    }

    // When: Check application title
    @When("I check the application title")
    public void checkApplicationTitle() {

        actualTitle = loginPage.getPageTitle();

        logger.info("Application Title: {}", actualTitle);
    }

    @Then("the application title should be {string}")
    public void verifyApplicationTitle(String expectedTitle) {

        logger.info("Expected Title: {}", expectedTitle);
        logger.info("Actual Title: {}", actualTitle);

        Assert.assertEquals(
                actualTitle,
                expectedTitle,
                "Application title does not match"
        );

        logger.info("Application title validation successful");
    }
    // When: Check application URL
    @When("I check the application URL")
    public void checkApplicationUrl() {

        actualUrl = loginPage.getCurrentUrl();

        logger.info("Application URL: {}", actualUrl);
    }

    // Then: Verify application URL
    @Then("the application URL should contain {string}")
    public void verifyApplicationUrl(String expectedUrl) {
        logger.info("Expected URL contains: {}", expectedUrl);
        logger.info("Actual URL: {}", actualUrl);

        Assert.assertTrue(
            actualUrl.contains(expectedUrl),
            "Application URL does not contain: " + expectedUrl
        );

        logger.info("Application URL validation successful");
    }

    // When: Refresh application
    @When("I refresh the application")
    public void refreshApplication() {

        loginPage.refreshPage();

        logger.info("Application refreshed successfully");
    }
}
