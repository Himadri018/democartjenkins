package testrunner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		features="src/test/resources/Democart.feature",
		glue= {"steps","base"},
		plugin = {"pretty",
		"html:target/Demo.html"},
		monochrome = true
		)

public class DemocartTestrunner extends AbstractTestNGCucumberTests {

}
