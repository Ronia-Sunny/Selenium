import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Excercise_6 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		WebElement computers = driver.findElement(By.linkText("COMPUTERS"));
		Actions actions = new Actions(driver);
		actions.moveToElement(computers).build().perform();
		WebElement notebooks = driver.findElement(By.linkText("Notebooks"));
		Thread.sleep(2000);
		notebooks.click();
		
		WebElement sort = driver.findElement(By.id("products-orderby"));
		Select select = new Select(sort);
		List<WebElement> options = select.getOptions();
		System.out.println("Number of values in 'Sort by' list box: " + options.size());
		for (int i = 0; i < options.size(); i++) 
		{
			
		   
		    select.selectByIndex(i);
		    
		}
		Thread.sleep(2000);
		driver.quit();
	}
}

