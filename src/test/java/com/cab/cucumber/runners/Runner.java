package com.cab.cucumber.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/com/cab/cucumber/features",
    glue = "com.cab.cucumber.definitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/CucumberHTMLReport.html",
        "junit:target/cucumber-reports/Cucumber.xml"
    },
    tags = "@Services or @Booking"
)
public class Runner extends AbstractTestNGCucumberTests {
    // No implementation needed here
}


