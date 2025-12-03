import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc1 extends reporter {
  @Test
  public void f() {
	  logger = extent.startTest("Test 1");
	  
	  System.out.println("Test 1 is running");
	  logger.log(LogStatus.PASS, "test1 is pass");
	  extent.endTest(logger);
  }
  
}
