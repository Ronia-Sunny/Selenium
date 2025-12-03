import org.testng.annotations.Test;

public class t2 {
  @Test
  public void f() throws InterruptedException {
	  int j;
	  for(j=0;j<=50;j++)
	  {
		  System.out.println("j = " + j);
		  Thread.sleep(2000);
	  }
  }
}
