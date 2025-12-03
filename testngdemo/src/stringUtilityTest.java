import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class stringUtilityTest 
{
  @Test
  public void findLengthTest() 
  {
	 String s = "java";
	  int expec = 4;
	  stringUtilityTest obj = new stringUtilityTest();
	  int actual = obj.findLengthTest();
	  assertEquals(actual, expec);
	 
  }

  
  
}
