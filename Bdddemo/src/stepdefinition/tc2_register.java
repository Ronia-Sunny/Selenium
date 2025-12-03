package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc2_register 
{

    @Given("the user wants to register")
    public void the_user_wants_to_register() 
    {
        System.out.println("User wants to register");
    }

    @When("he enters the username as {string} and password as {string}")
    public void he_enters_the_username_as_and_password_as(String username, String password) 
    {
        System.out.println("User enters username as: " + username + " and password as: " + password);
    }

    @Then("he reaches the welcome page")
    public void he_reaches_the_welcome_page() 
    {
        System.out.println("User successfully reached the welcome page");
    }
}
