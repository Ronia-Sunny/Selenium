package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class p4_partiallinkText {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		Thread.sleep(2000);
		WebElement shopping =
				driver.findElement(By.partialLinkText("Shopping"));
		shopping.click();
		Thread.sleep(5000);
		driver.quit();
	}

}
