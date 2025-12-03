package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class p2_byname {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		WebElement search = driver.findElement(By.name("NewsletterEmail"));
		search.sendKeys("dummy items");
		WebElement subscribe = driver.findElement(By.id("newsletter-subscribe-button"));
		subscribe.click();
		Thread.sleep(2000);
		driver.quit();
	}
}
