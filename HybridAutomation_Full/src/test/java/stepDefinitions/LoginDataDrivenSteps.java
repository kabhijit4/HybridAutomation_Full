package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import java.io.*;
import java.util.*;

public class LoginDataDrivenSteps {

    @Given("the user is on the login page")
    public void userOnLoginPage() {
        // Code to navigate to login page
        System.out.println("Navigated to login page.");
    }

    @When("the user enters username {string} and password {string}")
    public void userEntersCredentials(String username, String password) {
        // Code to enter username and password
        System.out.printf("Entered username: %s, password: %s%n", username, password);
    }

    @Then("the login should be {string}")
    public void loginShouldBe(String result) {
        // Code to verify login result (success/failure)
        System.out.printf("Login result should be: %s%n", result);
    }

    @When("the user tries to login with following credentials:")
    public void userTriesLoginWithCredentials(DataTable dataTable) {
        List<Map<String, String>> credentials = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : credentials) {
            String username = row.get("username");
            String password = row.get("password");
            // Code to enter username and password, perform login
            System.out.printf("DataTable login %s / %s%n", username, password);
        }
    }

    @Then("the login results should be displayed")
    public void loginResultsShouldBeDisplayed() {
        // Code to display results
        System.out.println("Displayed login results for DataTable.");
    }

    @When("the user logs in using credentials from external source")
    public void userLogsInUsingExternalSource() throws IOException {
        String filePath = "src/test/resources/data/loginData.xlsx";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                String username = values[0];
                String password = values[1];
                String expectedResult = values[2];
                // Code to enter username, password, perform login, and validate expectedResult
                System.out.printf("External source login: %s / %s, expected: %s%n", username, password, expectedResult);
            }
        }
    }

    @Then("the login results should be validated")
    public void loginResultsShouldBeValidated() {
        // Code to validate results
        System.out.println("Validated login results from external source.");
    }
}
