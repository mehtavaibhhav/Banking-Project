package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "@target/failed_scenarios.txt",
        glue = {"KingsleyGate.StepDef","TestComponents"},
        plugin = {
                "pretty",
                "json:target/cucumber-rerun.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class FailedScenariosRunner extends AbstractTestNGCucumberTests {
}
