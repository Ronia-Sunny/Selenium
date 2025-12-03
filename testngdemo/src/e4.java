import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class e4 {
	WebDriver driver;
  @Test(dataProvider = "dp")
  public void f(String n, String s) throws InterruptedException {
	  driver = new EdgeDriver();
	  
  driver.get("http://blazedemo.com");
  Select fromDropdown = new Select(driver.findElement(By.name("fromPort")));
  fromDropdown.selectByVisibleText(n);


  Select toDropdown = new Select(driver.findElement(By.name("toPort")));
  toDropdown.selectByVisibleText(s);

 
  driver.findElement(By.xpath("//input[@type='submit']")).click();

  
  Thread.sleep(2000); 
  
  driver.quit();
 
  }
  

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "Paris", "Berlin" },
      new Object[] { "Boston","Rome" },
      new Object[] { "Portland","New york" },
    };
  }
 
}
