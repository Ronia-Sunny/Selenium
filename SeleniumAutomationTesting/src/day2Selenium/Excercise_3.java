package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_3 {
	public static void main(String[] args) throws InterruptedException 
	{
        
        WebDriver driver = new EdgeDriver();
        driver.get("http://blazedemo.com");
        WebElement findFlights = 
        		driver.findElement(By.xpath("//input[@type='submit' and @value='Find Flights']"));
        WebElement findFlightsButton = 
        		driver.findElement(By.className("btn"));
        findFlights.click();
        findFlightsButton.click();
        Thread.sleep(2000);
        driver.quit();
	}
}
