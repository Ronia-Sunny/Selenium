//package stepdefinition;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//public class tc1_steps 
//{
//	
//	@Given("the user in the login page")
//	public void the_user_in_the_login_page() 
//	{
//	   System.out.println("the user in the login page");
//	}
//	
//	@When("he enters the valid details")
//	public void he_enters_the_valid_details() 
//	{
//	    
//		System.out.println("he enters the valid details");
//	}
//	
//	@Then("he reaches the HOME page")
//	public void he_reaches_the_home_page() 
//	{
//		System.out.println("he reaches the HOME page");
//	    
//	}
//
//
//
//}

package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_steps 
{

    @Given("the user in the login page")
    public void the_user_in_the_login_page() 
    {
        System.out.println("User is in the login page");
    }

    @When("he enters the valid details as {string}")
    public void he_enters_the_valid_details_as(String username) 
    {
        System.out.println("User enters the valid details as: " + username);
    }

    @Then("he reaches the HOME page")
    public void he_reaches_the_home_page() 
    {
        System.out.println("User successfully reached the HOME page");
    }
}