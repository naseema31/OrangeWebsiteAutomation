package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.UUID;
public class EducationPage {
    WebDriver driver;
    WebDriverWait wait;
    By qualificationsMenu = By.xpath("//span[normalize-space()='Qualifications']");
    By educationOption = By.xpath("//a[normalize-space()='Education']");
    By addButton = By.xpath("//button[normalize-space()='Add']");
    By educationLevelInput = By.xpath("//label[normalize-space()='Level']/parent::div/following-sibling::div//input");
    By saveButton = By.xpath("//button[@type='submit']");
    By successMessage = By.xpath("//p[normalize-space()='Successfully Saved']");

    public EducationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openQualificationsMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(qualificationsMenu)).click();
    }

    public void clickEducationOption() {
        wait.until(ExpectedConditions.elementToBeClickable(educationOption)).click();
    }

    public void clickAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public String enterEducationLevelDynamically() {
        String level = "Education_" + UUID.randomUUID().toString().substring(0, 6);
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(educationLevelInput));
        input.clear();
        input.sendKeys(level);
        System.out.println("Generated Education Level: " + level);
        return level;
    }

    public void clickSaveButton() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public boolean verifyEducationAdded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }
}