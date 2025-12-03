package saucedemopageObjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class loginpage 
{
    WebDriver driver;  
    public By usernameField = By.id("user-name");
    public By passwordField = By.id("password");
    public By loginButton = By.id("login-button");

    public loginpage(WebDriver driver) 
    {
        this.driver = driver;
    }
    
    public void enterUsername(String username) 
    {
        WebElement userInput = driver.findElement(usernameField);
        userInput.clear();
        userInput.sendKeys(username);
    }
    
    public void enterPassword(String password) 
    {
        WebElement passInput = driver.findElement(passwordField);
        passInput.clear();
        passInput.sendKeys(password);
    }

    public void clickLogin()
    {
        WebElement loginBtn = driver.findElement(loginButton);
        loginBtn.click();
    }
}

