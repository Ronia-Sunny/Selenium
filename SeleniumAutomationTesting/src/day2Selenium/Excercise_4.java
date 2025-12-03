package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_4 {
	public static void main(String[] args) throws InterruptedException 
	{
        
        WebDriver driver = new EdgeDriver();
        driver.get("http://blazedemo.com");
        Thread.sleep(2000);
        WebElement dest =
				driver.findElement(By.linkText("destination of the week!The Beach!"));
        dest.click();
//		WebElement destination =
//				driver.findElement(By.partialLinkText("destination"));
//		destination.click();
		Thread.sleep(5000);
		driver.quit();
	}
}
	
