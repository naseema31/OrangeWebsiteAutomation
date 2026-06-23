package StepDefinitions;

import io.cucumber.java.en.Given;
import org.testng.Assert;

import pages.LoginPage;
import utils.DriverFactory;


public class LoginSteps {


    LoginPage loginPage;


    @Given("user logs into OrangeHRM application with username {string} and password {string}")
    public void userLogsIntoOrangeHRM(String username, String password) {


        // Launch OrangeHRM application
        DriverFactory.getDriver()
                .get("https://opensource-demo.orangehrmlive.com/");


        // Initialize LoginPage object
        loginPage = new LoginPage(
                DriverFactory.getDriver()
        );


        // Perform complete login flow
        boolean loginStatus = loginPage.login(username, password);


        // Verify login success
        Assert.assertTrue(
                loginStatus,
                "Login failed - Dashboard not displayed"
        );


        System.out.println("Successfully logged into OrangeHRM");

    }

}