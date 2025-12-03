import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class p4_EnterText {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		WebElement register = 
				driver.findElement(By.linkText("Register"));
		register.click();
		WebElement fname = 
				driver.findElement(By.id("FirstName"));
		fname.sendKeys("Raju");
		Thread.sleep(5000);
		driver.quit();

	}
}
