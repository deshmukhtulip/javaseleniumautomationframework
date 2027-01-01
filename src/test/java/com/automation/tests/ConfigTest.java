package com.automation.tests;

import com.automation.config.ConfigReader;

public class ConfigTest {

    public static void main(String[] args) {

        System.out.println("Browser: "
                + ConfigReader.getProperty("browser"));

        System.out.println("Environment: "
                + ConfigReader.getProperty("environment"));

        System.out.println("Application URL: "
                + ConfigReader.getProperty("baseUrl"));

        System.out.println("Explicit Wait: "
                + ConfigReader.getIntProperty("explicitWait"));

        System.out.println("Headless: "
                + ConfigReader.getBooleanProperty("headless"));
    }
}