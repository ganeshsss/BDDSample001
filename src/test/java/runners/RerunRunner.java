package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "@test-output/report/failedScenarios.txt",
glue = {"stepdefinition"},
dryRun=false,
monochrome=true,
plugin= {"pretty",
		
}
)

public class RerunRunner extends AbstractTestNGCucumberTests{
	
	

}
