//import org.testng.annotations.Test;
//import org.testng.annotations.BeforeTest;
//import org.openqa.selenium.WebDriver;
//import org.testng.annotations.AfterTest;
//
//public class tc10_annotation 
//{
//	WebDriver driver;
//  @Test
//  public void f() 
//  {
//	  String expTitle = "Demo Web Shop";
//	  String actTitle = driver.getTitle();
//	  assertEquals(actTitle,expTitle);
//  }
//  
//  @BeforeTest
//  public void beforeTest() {
//  }
//
//  @AfterTest
//  public void afterTest() {
//  }
//
//}
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.openqa.selenium.WebDriver;
import static org.testng.Assert.assertEquals;

public class tc10_annotation 
{
    WebDriver driver;

    @BeforeTest
    public void beforeTest() {
        
        
      
       
       
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void f() {
        
        String expTitle = "Demo Web Shop";
        
       
        String actTitle = driver.getTitle();
        
       
        assertEquals(actTitle, expTitle, "Page title does not match!");
    }

    @AfterTest
    public void afterTest() {
       
        if (driver != null) {
            driver.quit();
        }
    }
}
