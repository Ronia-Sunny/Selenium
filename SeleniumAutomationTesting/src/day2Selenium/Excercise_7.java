package day2Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_7 {
	public static void main(String[] args) throws InterruptedException 
	{
        
        WebDriver driver = new EdgeDriver();
        driver.get("http://blazedemo.com");
        driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
        List<WebElement> Buttons = driver.findElements(By.xpath("//input[@value='Choose This Flight']"));	
        System.out.println("Number of buttons: " + Buttons.size());
        Thread.sleep(2000);
        driver.quit();
	}

}
