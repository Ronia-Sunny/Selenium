package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc_registration {

    WebDriver driver;
    
    @Given("the user is in registration page")
    public void the_user_is_in_registration_page() throws InterruptedException {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(2000);
        
        driver.findElement(By.linkText("Register")).click();
        Thread.sleep(1000);
        
        System.out.println("User is in the registration page");
    }

    @When("he enters valid {string} and valid {string} and valid {string} and valid {string}")
    public void he_enters_valid_details(String gender, String firstname, String lastname, String email) throws InterruptedException {
        
       
        if(gender.equalsIgnoreCase("Male")) {
            driver.findElement(By.id("gender-male")).click();
        } else if(gender.equalsIgnoreCase("Female")) {
            driver.findElement(By.id("gender-female")).click();
        }
        Thread.sleep(500);
        
       
        driver.findElement(By.id("FirstName")).sendKeys(firstname);
        
       
        driver.findElement(By.id("LastName")).sendKeys(lastname);
        
        
        driver.findElement(By.id("Email")).sendKeys(email);
        
       
        String password = "Pass@123";
        
        
        driver.findElement(By.id("Password")).sendKeys(password);
        
        
        driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
        
        Thread.sleep(1000);
        
       
        driver.findElement(By.id("register-button")).click();
        Thread.sleep(2000);
        
        System.out.println("User enters: Gender=" + gender + ", FirstName=" + firstname + 
                          ", LastName=" + lastname + ", Email=" + email);
    }

    @Then("the system navigates to home page of the user")
    public void the_system_navigates_to_home_page_of_the_user() throws InterruptedException {
        
       
        driver.findElement(By.xpath("//input[@value='Continue']")).click();
        Thread.sleep(2000);
        
        System.out.println("User successfully registered and navigated to home page");
        
        driver.quit();
    }
}