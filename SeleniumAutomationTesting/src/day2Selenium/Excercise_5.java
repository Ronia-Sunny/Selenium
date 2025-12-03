package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_5 {
	public static void main(String[] args) throws InterruptedException 
	{
        
        WebDriver driver = new EdgeDriver();
        driver.get("http://blazedemo.com");
        driver.findElement(By.linkText("home")).click();
        boolean expValue = false, actValue;
        WebElement rememberme = driver.findElement(By.id("Remember Me"));
        actValue = rememberme.isSelected();
        Thread.sleep(2000);
        if(expValue == actValue)
        {
        	System.out.println("Test is pass");
        	rememberme.click();
        }
        else
        {
        	System.out.println("Test is fail");
        }
        Thread.sleep(2000);
        driver.quit();
	}
}
