import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_1 {

	public static void main(String[] args) 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.advantageonlineshopping.com/#/");
		String actTitle = driver.getTitle();  
		if (actTitle.contains("Advantage Shopping")) 
		{
		      System.out.println("Title verification PASSED: " + actTitle);
		}
		else 
		{
		      System.out.println("Title verification FAILED");
		      driver.close();
		}
	}
}


