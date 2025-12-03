package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class p1_byid {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		WebElement search = driver.findElement(By.id("small-searchterms"));
		search.sendKeys("dummy items");
		WebElement searchbtn = driver.findElement(By.xpath("//input[@value='search']"));
		searchbtn.click();
		Thread.sleep(2000);
		driver.quit();
	}

}
