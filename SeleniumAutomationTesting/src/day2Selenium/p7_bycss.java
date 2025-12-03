package day2Selenium;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class p7_bycss {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Register")).click();
		WebElement email = driver.findElement(By.cssSelector("input#Email"));
		Random random = new Random();
		int randomNumber = random.nextInt(1000);
		String username = "tester";
		email.sendKeys(username + randomNumber+ "@gmail.com");
		Thread.sleep(5000);
		driver.quit();
	}

}
