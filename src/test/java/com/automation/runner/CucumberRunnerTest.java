package com.automation.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.automation.stepdef"},
    tags = "@guru_branch",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/report.html",
        "json:target/cucumber-reports/report.json"
    },
    monochrome = true,
    dryRun = false
)
public class CucumberRunnerTest {
    // This class will run Cucumber tests
    
    @org.junit.Test
    public void runCucumberFeatures() {
        // Cucumber framework will run features automatically
    }
}
