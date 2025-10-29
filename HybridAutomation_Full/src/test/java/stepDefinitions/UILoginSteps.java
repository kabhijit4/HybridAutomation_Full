package stepDefinitions;

import managers.FileReaderManager;
import managers.PageObjectManager;
import base.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class UILoginSteps {
    private PageObjectManager pom = new PageObjectManager(DriverFactory.getDriver());

    @Given("User opens app")
    public void openApp() {
        String url = FileReaderManager.getInstance().getConfigReader().getUiBaseUrl();
        pom.getLoginPage().goToLogin(url);
    }

    @When("User logs in with valid credentials")
    public void validLogin() {
        pom.getLoginPage().enterUser("standard_user");
        pom.getLoginPage().enterPass("secret_sauce");
        pom.getLoginPage().clickLogin();
    }

    @When("User logs in with invalid credentials")
    public void invalidLogin() {
        pom.getLoginPage().enterUser("locked_out_user");
        pom.getLoginPage().enterPass("wrong_pass");
        pom.getLoginPage().clickLogin();
    }

    @Then("User should see products list")
    public void productsList() {
        Assert.assertTrue(pom.getProductPage().getProductNames().size()>0);
    }

    @Then("Error message is shown")
    public void errorShown() {
        Assert.assertTrue(pom.getLoginPage().isErrorDisplayed());
    }
}
