package saucedemppageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class productspage {
    WebDriver driver;

    
    public productspage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;
    
    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private List<WebElement> addToCartButtons;

   
    public boolean verifyItemExists(String productName) 
    {
        for (WebElement product : productNames) 
        {
            if (product.getText().equalsIgnoreCase(productName)) 
            {
                return true;
            }
        }
        return false;
    }

   
    public void addToCart(String productName) 
    {
        for (WebElement product : productNames) 
        {
            if (product.getText().equalsIgnoreCase(productName)) 
            {
                WebElement addButton = product.findElement(
                        org.openqa.selenium.By.xpath("./ancestor::div[@class='inventory_item']//button"));
                addButton.click();
                break;
            }
        }
    }
}

