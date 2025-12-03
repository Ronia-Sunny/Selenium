import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class tc6_annotations {
  @Test
  public void tc1() 
  {
	  System.out.println("Test 1");
  }
  
  @Test
  public void tc2()
  {
	  System.out.println("Test 2");
  }
  @BeforeTest
  public void beforeMethod() 
  {
	  System.out.println("Befpre Method");
  }

  @AfterTest
  public void afterMethod()
  {
	  System.out.println("After Method");
  }

}
