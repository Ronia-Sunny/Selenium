import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_5 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new EdgeDriver();
        driver.get("http://demowebshop.tricentis.com");
		
        WebElement logo = driver.findElement(By.xpath("//div[@class='header-logo']//img"));
	     String logoSrc = logo.getAttribute("src");

	        if (logoSrc.contains("logo.png")) {
	            System.out.println("Verification PASSED: ");
	        } 
	        else 
	        {
	            System.out.println("Verification FAILED");
	            
	        }

	        Thread.sleep(2000);
	        driver.quit();
		
	}

}
