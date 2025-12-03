import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class e3 {
	WebDriver driver;
  @Test
  public void test1() throws InterruptedException 
  {
	  driver.findElement(By.xpath("//img[@src='/images/fish_icon.gif']")).click();
	  driver.findElement(By.linkText("Fish")).click();
	  driver.findElement( By.linkText("FI-FW-02")).click();
	  System.out.println("Test Fish is under execution");
	  Thread.sleep(2000);

  }
  @Test
  public void test2() throws InterruptedException
  {
	  driver.findElement(By.xpath("//img[@src='/images/dogs_icon.gif']")).click();
	  driver.findElement(By.linkText("Dogs")).click();
	  driver.findElement(By.linkText("K9-RT-01")).click();
	  System.out.println("Test dog is under execution");
	  Thread.sleep(2000);

  
  }
  @BeforeMethod
  public void beforeMethod()
  {
	  driver.get("https://petstore.octoperf.com/");
	  driver.findElement(By.linkText("Enter the store")).click();
	  System.out.println("Test started...");
  }

  @AfterMethod
  public void afterMethod() 
  {
	  System.out.println("Test execution is over...");
  }

  @BeforeTest
  public void beforeTest() {
	  driver = new EdgeDriver();
	  System.out.println("Browser launched");
  }

  @AfterTest
  public void afterTest() 
  {
	  driver.quit();
	  System.out.println("Test ended....");
  }

}
