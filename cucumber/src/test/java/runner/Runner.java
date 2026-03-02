package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions( 
		features ="C:\\Users\\Kavitha S\\eclipse-workspace"
				+ "\\selenium\\cucumber\\src\\test\\java\\cucumber",
	    glue = "com.app.stepdefinition",
	    dryRun = false,
	    monochrome = true
	)

public class Runner {

}
