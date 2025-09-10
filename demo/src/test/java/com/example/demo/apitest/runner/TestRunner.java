package com.example.apitest.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/com/example/apitest/features",
    glue = "com.example.apitest.steps"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
