package day2Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_6 {
    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new EdgeDriver();
        driver.get("http://blazedemo.com");

        
        driver.findElement(By.linkText("home")).click();

        
        WebElement loginHeading = driver.findElement(By.xpath("//label[text()='Login']"));
        String actualText = loginHeading.getText();
        String expectedText = "Login";

        if (actualText.equals(expectedText))
        {
            System.out.println("Verification PASSED: Login page is present");
        } 
        else 
        {
            System.out.println("Verification FAILED: Found " + actualText);
        }

        driver.quit();
    }
}
