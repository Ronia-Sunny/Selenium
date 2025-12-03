import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class tc7 {
  @Test(dataProvider = "dp")
  public void f(String username, String password) 
  {
	  System.out.println("Username: " + username);
	  System.out.println("Password:" + password);
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { 1, "a" },
      new Object[] { 2, "b" },
    };
  }
}
