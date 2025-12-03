package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_2 {
	public static void main(String[] args) throws InterruptedException 
	{
        
        WebDriver driver = new EdgeDriver();
        driver.get("http://blazedemo.com");
        WebElement welcomeText = driver.findElement(By.xpath("//h1"));
        String actualWelcome = welcomeText.getText();
        String expectedWelcome = "Welcome to the Simple Travel Agency!";
        if (actualWelcome.equals(expectedWelcome)) 
        {
            System.out.println("PASSED");
        } 
        else 
        {
            System.out.println("FAILED ");
        }
        Thread.sleep(2000);
        driver.quit();
	}
}
