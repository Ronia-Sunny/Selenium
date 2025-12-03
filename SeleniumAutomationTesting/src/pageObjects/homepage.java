package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class homepage 
{
    WebDriver driver;

   
    private By enterStoreButton = By.linkText("Enter the Store");

    public homepage(WebDriver driver)
    {
        this.driver = driver;
    }

    
    public StorePage enterStore() 
    {
        WebElement enterStore = driver.findElement(enterStoreButton);
        enterStore.click();
        return new StorePage(driver);
    }
}
