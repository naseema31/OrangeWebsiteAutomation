package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;


    // Locators
    By username = By.name("username");
    By password = By.name("password");
    By loginBtn = By.xpath("//button[@type='submit']");
    By dashboardText = By.xpath("//h6[text()='Dashboard']");


    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    // Complete Login Flow
    public boolean login(String user, String pass) {


        // Enter Username
        wait.until(ExpectedConditions.visibilityOfElementLocated(username))
                .sendKeys(user);


        // Enter Password
        wait.until(ExpectedConditions.visibilityOfElementLocated(password))
                .sendKeys(pass);


        // Click Login
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn))
                .click();


        // Verify Dashboard
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(dashboardText)
        ).isDisplayed();

    }

}