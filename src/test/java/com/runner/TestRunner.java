package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/Features",
    glue = "com.stepDefinitionTestNG", // ✅ Must match your step definition package
    plugin = {
    		"pretty", 
    		"html:target/cucumber-report.html",
    		"json:target/cucumber.json",
    		"junit:target/cucumber.xml",
    		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    		},
    tags = "@OrangeHRM"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
