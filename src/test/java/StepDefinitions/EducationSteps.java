package StepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

import pages.AdminPage;
import pages.EducationPage;
import utils.DriverFactory;

public class EducationSteps {

    AdminPage adminPage;
    EducationPage educationPage;

    @When("user opens Qualifications menu")
    public void userOpensQualificationsMenu() {
        educationPage = new EducationPage(DriverFactory.getDriver());
        educationPage.openQualificationsMenu();
    }

    @When("user clicks on Education option")
    public void userClicksOnEducationOption() {
        educationPage.clickEducationOption();
    }

    @When("user clicks on Education Add button")
    public void userClicksOnEducationAddButton() {
        educationPage.clickAddButton();
    }

    @When("user enters education level dynamically")
    public void userEntersEducationLevelDynamically() {
        educationPage.enterEducationLevelDynamically();
    }

    @When("user clicks on Education Save button")
    public void userClicksOnEducationSaveButton() {
        educationPage.clickSaveButton();
    }

    @Then("education level should be added successfully")
    public void educationLevelShouldBeAddedSuccessfully() {
        Assert.assertTrue(
                educationPage.verifyEducationAdded(),
                "Education level was not added"
        );
    }
}