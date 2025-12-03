import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc2 extends reporter {
  @Test
  public void f() {
	  logger = extent.startTest("Test2");
	  System.out.println("Test2 is running");
	  logger.log(LogStatus.FAIL,"test2 is fail");
	  assertTrue(false);
	  extent.endTest(logger);
  }

 
}
