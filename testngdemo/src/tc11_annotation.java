import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class tc11_annotation {
	WebDriver driver;
  @Test
  public void tc1_register() throws InterruptedException 
  {
	  driver.findElement(By.linkText("Register")).click();
	  driver.findElement(By.id("FirstName")).sendKeys("firstname");
	  driver.findElement(By.id("LastName")).sendKeys("lastname");
	  Thread.sleep(2000);
	  System.out.println("Register is running...");

  }
  
  public void tc2_login() throws InterruptedException
  {
	  driver.findElement(By.linkText("Log in")).click();
	  driver.findElement(By.id("Email")).sendKeys("user1");
	  driver.findElement(By.id("Password")).sendKeys("pass123");
	  Thread.sleep(2000);
	  System.out.println("Log in is running...");

  
  }
  @BeforeMethod
  public void beforeMethod()
  {
	  driver.get("http://demowebshop.tricentis.com");
	  System.out.println("Test started...");
  }

  @AfterMethod
  public void afterMethod() 
  {
	  System.out.println("Test ended...");
  }

  @BeforeTest
  public void beforeTest() {
	  driver = new EdgeDriver();
  }

  @AfterTest
  public void afterTest() 
  {
	  driver.quit();
  }

}
