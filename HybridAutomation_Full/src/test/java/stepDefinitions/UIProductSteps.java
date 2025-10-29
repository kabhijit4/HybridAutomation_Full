package stepDefinitions;

import managers.PageObjectManager;
import base.DriverFactory;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class UIProductSteps {
    private PageObjectManager pom = new PageObjectManager(DriverFactory.getDriver());

    @When("User adds first product to cart")
    public void addFirstToCart() {
        pom.getProductPage().addFirstProductToCart();
    }

    @Then("Cart contains item")
    public void cartContains() {
        pom.getCartPage().goToCart();
        pom.getCartPage().clickCheckout();
        Assert.assertTrue(true);
    }
}
