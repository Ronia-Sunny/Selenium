package day2Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_10 {
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.get("https://petstore.octoperf.com/");
        WebElement enterStoreLink = driver.findElement(By.xpath("//a[text()='Enter the Store']"));
        enterStoreLink.click();
        Thread.sleep(2000); 
        List<WebElement> images = driver.findElements(By.xpath("//div[@id='MainImageContent']//img"));
        System.out.println("Number of images: " + images.size());
        driver.quit();
	}
}
