
package com.automation.tests.hooks;

import com.automation.config.ConfigReader;
import com.automation.driver.DriverFactory;
import com.automation.tests.utils.LoggerUtils;
import com.automation.tests.utils.ScreenshotUtils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private static final Logger logger =
            LoggerUtils.getLogger(Hooks.class);

    @Before
    public void setUp() {
        logger.info("Starting browser...");

        DriverFactory.initDriver();

        String applicationUrl =
                ConfigReader.getProperty("url");

        DriverFactory.getDriver().get(applicationUrl);

        System.out.println(
                "Application launched: "
                        + DriverFactory.getDriver().getCurrentUrl()
        );
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();

        if (scenario.isFailed()) {
            logger.error("Scenario failed: {}", scenario.getName());

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(
                            driver,
                            scenario.getName()
                    );

            if (screenshotPath != null) {
                byte[] screenshot =
                        ((org.openqa.selenium.TakesScreenshot) driver)
                                .getScreenshotAs(
                                        org.openqa.selenium.OutputType.BYTES
                                );

                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure Screenshot"
                );
            }
        }

        DriverFactory.quitDriver();
        logger.info("Browser closed.");
    }
}
