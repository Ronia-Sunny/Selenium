package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_steps 
{
	WebDriver driver;
	
	 @Given("the user in the HOME page")
	    public void the_user_in_the_home_page() 
	 	{
	        driver = new EdgeDriver();
	        driver.get("https://petstore.octoperf.com/");
	    }

	    @When("he selects enter the store he selects the cats")
	    public void he_selects_enter_the_store_he_selects_the_cats() throws InterruptedException 
	    {
	        driver.findElement(By.linkText("Enter the Store")).click();
	        driver.findElement(By.xpath("//img[@src='../images/sm_cats.gif']")).click();
	        Thread.sleep(2000);
	        driver.quit();
	    }

	    @Then("he reaches the cats products window")
	    public void he_reaches_the_cats_products_window() 
	    {
	        System.out.println("User reached the cats products window");
	    }

	    @When("he selects enter the store he selects the dog")
	    public void he_selects_enter_the_store_he_selects_the_dog() throws InterruptedException 
	    {
	        driver.findElement(By.linkText("Enter the Store")).click();
	        driver.findElement(By.xpath("//img[@src='../images/sm_dogs.gif']")).click();
	        Thread.sleep(2000);
	        driver.quit();
	    }

	    @Then("he reaches the dog products window")
	    public void he_reaches_the_dog_products_window() 
	    {
	        System.out.println("User reached the dog products window");
	    }

	    @When("he selects enter the store he selects the fish")
	    public void he_selects_enter_the_store_he_selects_the_fish() throws InterruptedException 
	    {
	        driver.findElement(By.linkText("Enter the Store")).click();
	        driver.findElement(By.xpath("//img[@src='../images/sm_fish.gif']")).click();
	        Thread.sleep(2000);
	        driver.quit();
	    }

	    @Then("he reaches the fish products window")
	    public void he_reaches_the_fish_products_window() 
	    {
	        System.out.println("User reached the fish products window");
	        //driver.quit();
	    }	  
}

// if u are using 3 test cases just give different given conditions , add fish HOME page , dog home page etc...

