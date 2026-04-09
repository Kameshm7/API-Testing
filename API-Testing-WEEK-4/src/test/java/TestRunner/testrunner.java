package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/Feature/basic6.feature",
        glue = "StepDefnition",
        plugin = {"pretty"},
        monochrome = true
)
public class testrunner {
}