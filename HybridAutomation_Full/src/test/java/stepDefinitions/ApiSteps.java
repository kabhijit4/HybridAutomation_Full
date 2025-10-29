package stepDefinitions;

import api.endpoints.UserEndpoints;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.testng.Assert;

public class ApiSteps {
    private static Response response;

    @Given("I list users")
    public void listUsers() { response = UserEndpoints.listUsers(); }

    @Given("I get single user with id {int}")
    public void getSingleUser(int id) { response = UserEndpoints.singleUser(id); }

    @Given("I create user with name {string} and job {string}")
    public void createUser(String name, String job) { response = UserEndpoints.createUser(new api.models.User(name, job)); }

    @Then("status code should be {int}")
    public void statusShouldBe(int code) { Assert.assertEquals(response.getStatusCode(), code); }
}
