package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class StorePage 
{
    WebDriver driver;

   
    private By fishCategoryLink = By.linkText("Fish");

    public StorePage(WebDriver driver) {
        this.driver = driver;
    }

   
    public FishPage selectFishCategory() {
        WebElement fishCategory = driver.findElement(fishCategoryLink);
        fishCategory.click();
        return new FishPage(driver); 
    }
}

	
	


