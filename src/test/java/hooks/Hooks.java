package hooks;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import utils.DriverFactory;



public class Hooks {


    @Before
    public void setup() throws Exception {

        DriverFactory.initializeDriver();

    }



    @After
    public void tearDown()
    {

        DriverFactory.quitDriver();

    }


}