import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class reporter {
	public static ExtentReports extent;
	public static ExtentTest logger;
		
	
  @Test
  public void f() {
  }
  @BeforeSuite
  public void beforeSuite() {
	  extent = new ExtentReports("C:\\Selenium Demo\\Mavenextentreports\\TestReports\\reports.html",true);
  }

  @AfterSuite
  public void afterSuite() 
  {
	  extent.flush();
  }

}
