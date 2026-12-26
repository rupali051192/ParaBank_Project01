package driversetup;

import config.ConfigReader;
import config.EnvironmentConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class DriverFactory {

    public static WebDriver driver;
    public static EnvironmentConfig environmentConfig;

    public static void setup(){
        environmentConfig = ConfigReader.getActiveEnvironment();
        if(environmentConfig.getBrowserName().equalsIgnoreCase("Chrome")){
            ChromeOptions option = new ChromeOptions();
            option.addArguments("--password-store=basic");
            driver = new ChromeDriver(option);

        }
        if(environmentConfig.getBrowserName().equalsIgnoreCase("Firefox")) {
            FirefoxOptions option = new FirefoxOptions();
            option.addArguments("--password-store=basic");
            driver = new FirefoxDriver(option);
        }
        if(environmentConfig.getBrowserName().equalsIgnoreCase("Edge")){
            driver = new EdgeDriver();

        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));
        System.out.println("Opening the URL : " + environmentConfig.getBaseUrl());
        driver.get(environmentConfig.getBaseUrl());

    }
    public static WebDriver getDriver(){return driver ;}
    public static void tearDown(){
        if(driver!= null)
        {
            driver.quit();
            driver = null;
        }
    }





}
