package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

			features="src/test/resources/Features/Login.feature",
			glue="stepDefenitions",
			monochrome=true,
			plugin={"pretty"}

			)

			public class TestRunner extends AbstractTestNGCucumberTests {

			}


