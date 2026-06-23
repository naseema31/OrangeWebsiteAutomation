package runners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
    @CucumberOptions(
            features = "src/test/resources/features",
            glue = {"StepDefinitions",
                    "hooks"},
            plugin = {
                    "pretty",
                    "html:target/cucumber-report.html",
                    "json:target/cucumber.json"},
            monochrome = true,
            publish = true,
            tags="@adduser")
    public class TestRunner extends AbstractTestNGCucumberTests {
    }

