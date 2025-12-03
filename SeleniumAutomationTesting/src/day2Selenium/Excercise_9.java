package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_9 {
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("https://petstore.octoperf.com/");
		 WebElement welcomeText = driver.findElement(By.xpath("//body"));
	     String actualText = welcomeText.getText();
	     String expectedText = "Welcome to JPetStore 6"; 
	     if (actualText.contains(expectedText))
	     {
	        System.out.println("PASSED");
	     } 
	     else
	     {
	        System.out.println("FAILED");
	     }
	     Thread.sleep(2000);
	     driver.quit();
	    
	}
}
