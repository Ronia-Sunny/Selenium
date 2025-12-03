package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_steps {

	
	@Given("i am new")
	public void i_am_new() {
	    
	    System.out.println("i am new");
	}

	@When("i test")
	public void i_test() {
	    
		System.out.println("i test");
	}

	@Then("it is working")
	public void it_is_working() {
	    
		System.out.println("it is working");
	}

}
