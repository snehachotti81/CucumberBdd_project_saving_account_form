package hooks;
import factory.DriverFactory;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        // start driver
        DriverFactory.initDriver();
        // start extent test
        ExtentManager.createTest(scenario.getName());
        ExtentManager.getTest().info("Scenario started: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        ExtentTest test = ExtentManager.getTest();
        try {
            if (scenario.isFailed()) {
                String path = ScreenshotUtil.takeScreenshot(DriverFactory.getDriver(), scenario.getName());
                if (path != null) {
                    test.fail("Scenario failed. Screenshot attached",
                            MediaEntityBuilder.createScreenCaptureFromPath(path).build());
                } else {
                    test.fail("Scenario failed. Screenshot unavailable.");
                }
            } else {
                String path = ScreenshotUtil.takeScreenshot(DriverFactory.getDriver(), scenario.getName());
                if (path != null) test.pass("Scenario passed", MediaEntityBuilder.createScreenCaptureFromPath(path).build());
            }
        } catch (Exception e) {
            test.warning("Exception in afterScenario: " + e.getMessage());
        } finally {
            ExtentManager.getExtent().flush();
            // quit driver
            DriverFactory.quitDriver();
            ExtentManager.removeTest();
        }
    }
}
