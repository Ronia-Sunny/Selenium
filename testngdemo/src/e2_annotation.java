import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class e2_annotation {
	WebDriver driver;
  @Test
  public void f() throws InterruptedException {
	  Select from = new Select(driver.findElement(By.name("fromPort")));
	  from.selectByVisibleText("Portland");
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
	  
	  String expTitle = "BlazeDemo - reserve";
	  String actTitle = driver.getTitle();
	  assertEquals(actTitle, expTitle);
  }
  

  @BeforeTest
  public void beforeTest() {
	  driver = new EdgeDriver();
	  driver.get("https://blazedemo.com");
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
