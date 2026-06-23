package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;


public class DriverFactory {

    private static WebDriver driver;


    public static void initializeDriver() throws Exception {

        ChromeOptions options = new ChromeOptions();
        System.setProperty("webdriver.chrome.driver", "/Users/syed/Downloads/Orange/src/test/resources/chrome/chromedriver");
        driver = new ChromeDriver();


        driver.manage().window().maximize();

    }


    public static WebDriver getDriver() {

        return driver;

    }


    public static void quitDriver() {

        driver.quit();

    }

}