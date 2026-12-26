package hooks;

import driversetup.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import utility.ScreenshotUtility;

public class CoreHooks extends DriverFactory {

        private WebDriver driver;

        @Before
        public void beforeScenario(Scenario scenario){
            setup();

            this.driver = getDriver();
            System.out.println("Browser launch for Scenario : " + scenario.getName());
        }
        @After
        public void afterScenario(Scenario scenario){
            if(scenario.isFailed()){
                System.out.println("Scenario Failed : " + scenario.getName());
                ScreenshotUtility.captureScreenshot(driver, scenario.getName());
            }
            tearDown();
            System.out.println("Browser Closed after scenario : " + scenario.getName());
        }

    }


