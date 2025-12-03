import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

//import

public class tc13_extentreports
{
  
	  ExtentReports extent;
	  ExtentTest logger;
	  
	  @Test
	  public void tc1()
	  {
		  logger = extent.startTest("test1");
		  assertTrue(true);
		  System.out.println("Test1 is running");
		  logger.log(LogStatus.PASS, "Test1 is pass");
		  extent.endTest(logger);
	  }
	  
	  

	  @Test
	  public void tc2()
	  {
		  logger = extent.startTest("test2");
		  assertTrue(false);
		  System.out.println("Test2 is running");
		  logger.log(LogStatus.FAIL, "Test2 is fail");
		  extent.endTest(logger);
	  }
	  
	  @BeforeTest
	  public void startTest()
	  {
		  extent = new ExtentReports("C:\\Selenium Demo\\testingdemo.html", true);
	  }
	  
	  @AfterTest
	  public void endTest()
	  {
		  extent.flush();
		  extent.close();
	  }
  }

