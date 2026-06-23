package StepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

import pages.AdminPage;
import pages.AddUserPage;
import utils.DriverFactory;

public class AdminUserSteps {
    AdminPage adminPage;
    AddUserPage addUserPage;
    String generatedUsername;
    @When("user clicks on Admin menu")
    public void clickAdminMenu() {
        adminPage = new AdminPage(DriverFactory.getDriver());
        adminPage.clickAdmin();
    }

    @When("user clicks on Add button")
    public void clickAddButton() {
        adminPage.clickAdd();
        addUserPage = new AddUserPage(DriverFactory.getDriver());
    }

    @When("user selects user role as {string}")
    public void selectUserRole(String role) {
        addUserPage.selectUserRole(role);
    }

    @When("user enters employee name {string}")
    public void enterEmployeeName(String name) {
        addUserPage.enterEmployeeName(name);
    }

    @When("user enters dynamic username")
    public void enterDynamicUsername() {
        generatedUsername = addUserPage.enterDynamicUsername();
        System.out.println("Generated Username: " + generatedUsername);
    }

    @When("user selects status as {string}")
    public void selectStatus(String status) {
        addUserPage.selectStatus(status);
    }

    @When("user enters password {string}")
    public void enterPassword(String password) {
        addUserPage.enterPassword(password);
    }

    @When("user clicks Save button")
    public void clickSave() {
        addUserPage.clickSave();
    }

    @Then("user should see user created successfully")
    public void verifyUserCreation() {
        Assert.assertTrue(addUserPage.verifyUserCreated(), "User creation failed");
    }
}