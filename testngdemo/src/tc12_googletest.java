import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;

public class tc12_googletest {
  @Test(dataProvider = "dp")
  public void f(String searchText ) throws InterruptedException {
	  WebDriver driver = new EdgeDriver();
	  driver.get("http://www.google.co.in");
	  driver.findElement(By.name("q")).sendKeys(searchText);
	  driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
	  Thread.sleep(2000);
	  driver.quit();
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "Selenium" },
      new Object[] {"jmeter"},
      new Object[] {"rational functional tester"},
    };
  }
}
