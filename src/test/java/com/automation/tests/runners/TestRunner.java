
package com.automation.tests.runners;

import com.automation.tests.retry.RetryAnalyzer;
import com.automation.tests.retry.RetryListener;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(RetryListener.class)
@CucumberOptions(

    features = "src/test/resources/features",

    glue = {
        "com.automation.tests.stepdefinitions",
        "com.automation.tests.hooks"
    },

    plugin = {
    "pretty",
    "html:target/cucumber-reports/cucumber.html",
    "json:target/cucumber-reports/cucumber.json",
    "rerun:target/failed-scenarios.txt"
},

    monochrome = true,
    dryRun = false
)

public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @Override
    @Test(dataProvider = "scenarios", retryAnalyzer = RetryAnalyzer.class)
    public void runScenario(
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper) {
        super.runScenario(pickleWrapper, featureWrapper);
    }
}
