import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class p10_radiobutton {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		List<WebElement> poll = 
				driver.findElements(By.name("pollanswers-1"));
		int totalValues = poll.size();
		int i = 0;
		for(i=0; i<totalValues;i++)
		{
			poll.get(i).click();
			Thread.sleep(2000);
		}
		driver.quit();
	}

}
