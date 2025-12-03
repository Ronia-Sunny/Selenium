package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks 
{
	@Before
	public void before()
	{
		System.out.println("Launching Browser");
	}
	
	@After
	public void after()
	{
		System.out.println("Browser closed");
	}

}
