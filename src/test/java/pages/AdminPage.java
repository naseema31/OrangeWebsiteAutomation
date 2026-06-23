package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class AdminPage {


    WebDriver driver;
    WebDriverWait wait;


    By adminMenu =
            By.xpath("//span[text()='Admin']");


    By addButton =
            By.xpath("//button[text()=' Add ']");



    public AdminPage(WebDriver driver)
    {
        this.driver=driver;
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    }



    public void clickAdmin()
    {

        wait.until(
                ExpectedConditions.elementToBeClickable(adminMenu)
        ).click();

    }



    public void clickAdd()
    {

        wait.until(
                ExpectedConditions.elementToBeClickable(addButton)
        ).click();

    }

}