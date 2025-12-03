package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class FishPage
{
    WebDriver driver;

   
    private By fishItem = By.xpath("//a[contains(text(),'Fish')]");  
    private By addToCartButton = By.name("f_add");

    public FishPage(WebDriver driver) {
        this.driver = driver;
    }

     public void addFishToCart() {
        WebElement fish = driver.findElement(fishItem);
        fish.click();

        WebElement addToCart = driver.findElement(addToCartButton);
        addToCart.click();
    }
}


