package com.fackerestapi.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features", 
				glue = "com.fackerestapi.steps", 	
				plugin = { "pretty",
						"html:target/cucumber-report.html", 
						"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
						"json:target/cucumber.json" },

		snippets = CucumberOptions.SnippetType.UNDERSCORE, monochrome = true)

public class Runner_Facker extends AbstractTestNGCucumberTests {

}
