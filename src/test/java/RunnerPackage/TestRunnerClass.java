package RunnerPackage;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
features="C:\\Users\\Admin\\eclipse-workspace\\BDDCucumber\\src\\test\\resources\\orangeFeature.feature",
glue="StepPackage",
publish=true,
plugin= {"pretty", "html:taget/output.html", "junit:target/output.xml", "json:target.output.json"},
dryRun=false,
monochrome=true
)

public class TestRunnerClass {
	

}
