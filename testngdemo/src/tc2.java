import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc2 extends reporter{
  @Test
  public void f() {
	  logger = extent.startTest("Test 2");
	  
	  System.out.println("Test 2 is running");
	  logger.log(LogStatus.PASS, "test2 is pass");
	  extent.endTest(logger);
	 
  }
}