package testCases1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class tc2_login1 
{
    static WebDriver driver;
    static pageObjects.homepage homepage;
    pageObjects.StorePage StorePage;
    pageObjects.FishPage FishPage;

   
    public static void main(String[] args) 
    {
        
    
        driver = new EdgeDriver();
        driver.get("https://petstore.octoperf.com/");

       
        homepage = new pageObjects.homepage(driver);
    }

   
    public void testAddFishToCart()
    {
       
        StorePage = homepage.enterStore();
        FishPage = StorePage.selectFishCategory();
        FishPage.addFishToCart();

        
    }

    {
    try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		
		e.printStackTrace();
	}
        driver.quit();
  
}
}

