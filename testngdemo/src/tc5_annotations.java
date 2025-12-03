import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class tc5_annotations {
  @Test
  public void tc1() 
  {
	  System.out.println("Testcase 1");
  }
  
  @Test
  public void tc2()
  {
	  System.out.println("Testcase 2");
  }
  @BeforeMethod
  public void beforeMethod() 
  {
	  System.out.println("Befpre Method");
  }

  @AfterMethod
  public void afterMethod()
  {
	  System.out.println("After Method");
  }

}
