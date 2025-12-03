import org.testng.annotations.Test;

public class tc4_dependsonMethods 
{
  @Test
  public void login() 
  {
	  System.out.println("Login");
  }
 
  @Test(dependsOnMethods= {"Login"})
  public void createOrder()
  {
	  System.out.println("Creating order");
  }
  
  @Test(dependsOnMethods= {"createOrder"})
  public void updateOrder()
  {
	  System.out.println("Updating order");
  }
  
  @Test(dependsOnMethods= {"updateOrder"})
  public void deleteOrder()
  {
	  System.out.println("Deleting order");
  }
  
  @Test(dependsOnMethods= {"deleteOrder"})
  public void logout()
  {
	  System.out.println("Logout");
  }
}
