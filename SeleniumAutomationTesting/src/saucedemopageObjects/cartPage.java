package saucedemopageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class cartPage 
{
    WebDriver driver;
    public By checkoutButton = By.xpath("//button[@id='checkout']");
    public By firstNameField = By.xpath("//input[@id='first-name']");
    public By lastNameField = By.xpath("//input[@id='last-name']");
    public By zipCodeField = By.xpath("//input[@id='postal-code']");

    public cartPage(WebDriver driver) 
    {
        this.driver = driver;
    }
  
    public void clickCheckout() 
    {
        WebElement checkout = driver.findElement(checkoutButton);
        checkout.click();
    }

    public void enterFirstName(String firstName) 
    {
        WebElement firstNameInput = driver.findElement(firstNameField);
        firstNameInput.sendKeys(firstName);
    }

    public void enterLastName(String lastName) 
    {
        WebElement lastNameInput = driver.findElement(lastNameField);
        lastNameInput.sendKeys(lastName);
    }
 
    public void enterZip(String zip) 
    {
        WebElement zipInput = driver.findElement(zipCodeField);
        zipInput.sendKeys(zip);
    }
}
