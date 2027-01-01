
package com.automation.tests;

import com.automation.config.ConfigReader;
import com.automation.driver.DriverFactory;

import org.openqa.selenium.WebDriver;

public class DriverTest {

    public static void main(String[] args) {

        try {

            System.out.println("Starting Chrome browser...");

            DriverFactory.initDriver();

            WebDriver driver = DriverFactory.getDriver();

            String url =
                    ConfigReader.getProperty("baseUrl");

            driver.get(url);

            System.out.println(
                    "Browser: " + driver.getTitle());

            System.out.println(
                    "Current URL: " + driver.getCurrentUrl());

            System.out.println(
                    "Chrome launched successfully!");

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            DriverFactory.quitDriver();

            System.out.println("Browser closed.");
        }
    }
}
