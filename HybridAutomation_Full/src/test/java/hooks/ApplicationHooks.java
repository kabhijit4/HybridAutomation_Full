package hooks;

import base.DriverFactory;
import managers.FileReaderManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ApplicationHooks {
    @Before("@UI")
    public void beforeUIScenario() {
        String browser = FileReaderManager.getInstance().getConfigReader().getBrowser();
        DriverFactory.initDriver(browser);
    }
    @After("@UI")
    public void afterUIScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            final byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        DriverFactory.quitDriver();
    }
}
