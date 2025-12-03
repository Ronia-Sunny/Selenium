import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc3 extends reporter {
  @Test
  public void f() {
logger = extent.startTest("Test 3");
	  
	  System.out.println("Test 3 is running");
	  logger.log(LogStatus.PASS, "test3 is pass");
	  extent.endTest(logger);
  }
}
