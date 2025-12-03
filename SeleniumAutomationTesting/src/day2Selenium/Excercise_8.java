package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_8 {
	public static void main(String[] args) throws InterruptedException 
	{
        
        WebDriver driver = new EdgeDriver();
        driver.get("https://petstore.octoperf.com/");
        WebElement enterstore = driver.findElement(By.xpath("//a[text()='Enter the Store']"));
        enterstore.click();
        Thread.sleep(2000);
        System.out.println("Link clicked");
       // Thread.sleep(2000);
        driver.quit();
	}

}
