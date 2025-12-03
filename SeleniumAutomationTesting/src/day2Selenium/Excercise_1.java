package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Excercise_1 {
    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new EdgeDriver();

        driver.get("http://blazedemo.com");

        WebElement departureCity = driver.findElement(By.name("fromPort"));

        
        Select select = new Select(departureCity);

        
        WebElement defaulto = select.getFirstSelectedOption();
        System.out.println("Default Departure City: " + defaulto.getText());

        
        WebElement defaultCityByXpath = driver.findElement(
        	    By.xpath("//select[@name='fromPort']/option[1]")
        	);
        	System.out.println("Default Departure City (XPath): " + defaultCityByXpath.getText());


        driver.quit();
    }
}
