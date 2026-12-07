package ua.edu.kibit.bdd;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;

public class AccountApiSteps {
    @Given("a valid account payload")
    public void givenValidAccountPayload() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("a POST request is sent to create an account")
    public void sentCreateAccountRequest() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("the account is successfully created with status code {int} and message {string}")
    public void verifyAccountCreatedSuccessfully(int statusCode, String statusMessage) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
