package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;

public class tc_login {

    WebDriver driver;
    
    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() throws InterruptedException {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(1000);
        
       
        driver.findElement(By.linkText("Log in")).click();
        Thread.sleep(1000);
        
        System.out.println("User is on the login page");
    }

    @When("he enters valid username {string} and valid password {string}")
    public void he_enters_valid_credentials(String username, String password) throws InterruptedException {
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).sendKeys(password);
        Thread.sleep(500);
        
       
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(2000);
        
        System.out.println("User enters valid credentials: " + username);
    }

    @When("he enters invalid username {string} and invalid password {string}")
    public void he_enters_invalid_credentials(String username, String password) throws InterruptedException {
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).sendKeys(password);
        Thread.sleep(500);
        
      
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(2000);
        
        System.out.println("User enters invalid credentials: " + username);
    }

    @Then("he should be logged in successfully")
    public void he_should_be_logged_in_successfully() {
        System.out.println("User logged in successfully");
    }

    @And("he reaches the home page")
    public void he_reaches_the_home_page() throws InterruptedException {
        System.out.println("User reached the home page");
        Thread.sleep(1000);
        driver.quit();
    }

    @Then("he should see an error message")
    public void he_should_see_an_error_message() {
        String errorMessage = driver.findElement(By.xpath("//div[@class='validation-summary-errors']")).getText();
        System.out.println("Error message displayed: " + errorMessage);
    }

    @And("he should remain on the login page")
    public void he_should_remain_on_the_login_page() throws InterruptedException {
        System.out.println("User remains on the login page");
        Thread.sleep(1000);
        driver.quit();
    }
}