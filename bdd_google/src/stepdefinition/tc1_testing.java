package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_testing {

    WebDriver driver;
    
    @Given("the user in the google page")
    public void the_user_in_the_google_page() throws InterruptedException {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        Thread.sleep(2000);
        System.out.println("User is in the Google page");
    }

    @When("he enters the {string} to search and submits")
    public void he_enters_the_to_search_and_submits(String keyword) throws InterruptedException {
        driver.findElement(By.name("q")).sendKeys(keyword);
        Thread.sleep(1000);
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
        Thread.sleep(2000);
        System.out.println("User enters the keyword: " + keyword + " to search and submits");
    }

    @Then("the user clicks the firast link")
    public void the_user_clicks_the_firast_link() throws InterruptedException {
        driver.findElement(By.xpath("(//h3)[1]")).click();
        Thread.sleep(2000);
        System.out.println("User clicks the first link");
       
        driver.quit();
    }
}