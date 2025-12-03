package saucedemopageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class productsPage 
{
    WebDriver driver;
    public productsPage(WebDriver driver) 
    {
        this.driver = driver;
    }

    public boolean verifyItemExists(String productName) 
    {
        try 
        {
            WebElement product = driver.findElement
            		(By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']"));
            return product.isDisplayed();
        } 
        catch (Exception e) 
        {
            return false;
        }
    }
 
    public void addToCart(String productName) 
    {
        WebElement addButton = driver.findElement
        		(By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button"));
        addButton.click();
    }
}
