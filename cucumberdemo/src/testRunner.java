
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
	
	@RunWith(Cucumber.class)
	@CucumberOptions(features="features",glue= {"steps"}, tags= "@test")
//		"@test",	plugin = { "pretty", "html:target/cucumber-reports" },
//			monochrome = true)
//			plugin = { "pretty", "json:target/cucumber-reports/Cucumber.json" },
//			monochrome = true)
//	plugin = { "pretty", "junit:target/cucumber-reports/Cucumber.xml" },
//	monochrome = true)

	public class testRunner
	{
		
	}



