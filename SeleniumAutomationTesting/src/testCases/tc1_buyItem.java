package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class tc1_buyItem {
    public static void main(String[] args) throws InterruptedException 
    {
      
        WebDriver driver = new EdgeDriver();
       
        driver.get("https://www.saucedemo.com/");

       
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String productName = "Sauce Labs Backpack";
        boolean itemExists = driver.findElement(By.xpath("//div[text()='" + productName + "']")).isDisplayed();
        if (itemExists)
        {           
            driver.findElement(By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button")).click();
            System.out.println(productName + " added to cart.");
        } 
        else 
        {
            System.out.println("Product not found!");
        }
        
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("John");
        driver.findElement(By.id("last-name")).sendKeys("Doe");
        driver.findElement(By.id("postal-code")).sendKeys("90210");
        driver.findElement(By.id("continue")).click();
       
        Thread.sleep(3000);
        driver.quit();
    }
}

