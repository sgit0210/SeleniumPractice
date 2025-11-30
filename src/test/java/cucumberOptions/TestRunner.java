package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features",
					glue="stepDefinition",
					monochrome=true,
					plugin= {"html:target/cucumber_report.html"})
	

public class TestRunner extends AbstractTestNGCucumberTests {

}
