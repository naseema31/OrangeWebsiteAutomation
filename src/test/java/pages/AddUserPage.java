package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.UUID;
public class AddUserPage {
    WebDriver driver;
    WebDriverWait wait;
    By employeeName = By.xpath("//input[@placeholder='Type for hints...']");
    By username = By.xpath("//label[text()='Username']/parent::div/following-sibling::div//input");
    By password = By.xpath("//label[text()='Password']/parent::div/following-sibling::div//input");
    By confirmPassword = By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::div//input");
    By saveButton = By.xpath("//button[@type='submit']");
    By successMessage = By.xpath("//p[normalize-space()='Successfully Saved']");

    By userRoleDropdown = By.xpath("//label[text()='User Role']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text')]");
    By statusDropdown = By.xpath("//label[text()='Status']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text')]");

    By employeeSuggestion = By.xpath("//div[@role='listbox']//span");

    public AddUserPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void enterEmployeeName(String name) {
        WebElement emp = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeName));
        emp.clear();
        emp.sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(employeeSuggestion)).click();
    }

    public String enterDynamicUsername() {
        String dynamicUser = "user" + UUID.randomUUID().toString().substring(0, 6);
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        userField.clear();
        userField.sendKeys(dynamicUser);
        return dynamicUser;
    }
    public void selectUserRole(String role) {
        selectDropdown(userRoleDropdown, role);
    }

    public void selectStatus(String status) {
        selectDropdown(statusDropdown, status);
    }

    private void selectDropdown(By dropdownLocator, String value) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", dropdown);
        dropdown.click();
        By option = By.xpath("//div[@role='listbox']//span[normalize-space()='" + value + "']");
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    public void enterPassword(String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPassword)).sendKeys(pass);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public boolean verifyUserCreated() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }
}