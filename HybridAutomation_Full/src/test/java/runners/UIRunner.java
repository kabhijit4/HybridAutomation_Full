package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
    features = "src/test/resources/features/UI/login_data_driven.feature",
    glue = {"stepDefinitions", "hooks"},
    plugin = {
        "pretty",
        "json:target/ui-cucumber.json",
        "html:target/ui-cucumber-html-report",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    monochrome = true
)
public class UIRunner extends AbstractTestNGCucumberTests
{
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() 
    { 
        return super.scenarios(); 
    }
}
