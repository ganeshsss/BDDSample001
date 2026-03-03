package runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src\\test\\resources\\taggedfeatures\\",
glue = {"stepdefinition"},
dryRun=false,
monochrome=true,
plugin= {"pretty",
		"html:test-output/report/HTMLReport.html",
		
//		"json:test-output/report/JsonReport.json",
//		"rerun:test-output/report/failedScenarios.txt",
//		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
}
//tags = "@SmokeTest"
//tags = "@SmokeTest or @RegressionTest"
//tags = "@SmokeTest and  @RegressionTest"
//tags = "not @SmokeTest"
//tags = "@PhaseTwo"
//tags = "@PhaseOne and @SmokeTest"
//tags = "@PhaseOne and @SmokeTest or @PhaseTwo and @SmokeTest"
//tags = "@PhaseOne and not @SmokeTest or @PhaseTwo and @SmokeTest"

)
public class CRMRunner extends AbstractTestNGCucumberTests {

}
