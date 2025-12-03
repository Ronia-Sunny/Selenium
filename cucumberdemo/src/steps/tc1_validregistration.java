package steps;

//import io.cucumber.java.After;
//import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_validregistration {
	
//	@Before
//	public void f()
//	{
//		System.out.println("Launching browser");
//	}
	
	@When("I do this activity positively")
	public void i_do_this_activity_positively()
	{
		System.out.println("Positive input");
	   
	}
	@Then("I get this")
	public void i_get_this()
	{
	   System.out.println("Positive message");
	}



	
	
//	@When("I enter the valid register details")
//	public void i_enter_the_valid_register_details() 
//	{
//	    System.out.println("I enter the valid register details");
//	}
//	@Then("my account has been registered")
//	public void my_account_has_been_registered() 
//	{
//	    System.out.println("my account has been registered");
//	}
//
//	@After
//	public void f1()
//	{
//		System.out.println("Browser closed");
//	}


}
