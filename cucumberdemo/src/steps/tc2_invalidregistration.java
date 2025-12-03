package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc2_invalidregistration
{
	
	@When("I do this activity negatively")
	public void i_do_this_activity_negatively() 
	{
		System.out.println("Negative input");
	   
	}
	@Then("I don't get this")
	public void i_don_t_get_this() 
	{
	   System.out.println("Error message");
	}



	
	

//	@When("I enter the invalid register details")
//	public void i_enter_the_invalid_register_details() 
//	{
//	    System.out.println("He enters invalid details");
//	}
//	@Then("the system generates an error message")
//	public void the_system_generates_an_error_message() 
//	{
//		System.out.println("Gets an error message");
//	}




}
