
package com.automation.tests.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "@target/failed-scenarios.txt",

    glue = {
        "com.automation.tests.stepdefinitions",
        "com.automation.tests.hooks"
    },

    plugin = {
        "pretty",
        "html:target/cucumber-reports/failed-rerun.html"
    },

    monochrome = true,
    dryRun = false
)

public class FailedTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
