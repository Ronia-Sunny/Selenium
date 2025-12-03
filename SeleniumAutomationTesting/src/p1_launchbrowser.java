import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class p1_launchbrowser {

	public static void main(String[] args) 
	{
		WebDriver driver;
		driver = new EdgeDriver();
		String s;
		driver.get("http://www.google.co.in");
		s = driver.getTitle();
		System.out.println(s);
		driver.quit();
	}

}
