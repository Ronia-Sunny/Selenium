

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class tc_buyFish {
    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://petstore.octoperf.com/actions/Catalog.action";

    @BeforeClass
    public void setUp() {
        System.out.println("=== Setting up BuyFishTest ===");
        
        
        WebDriver driver = new EdgeDriver();
        
       
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        
        driver.get(BASE_URL);
        System.out.println("Navigated to JPetStore: " + BASE_URL);
    }

    @Test(priority = 1, description = "Verify Fish category page loads")
    public void testNavigateToFishCategory() {
        System.out.println("\n--- Test 1: Navigate to Fish Category ---");
        
       
        WebElement fishLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//area[@alt='Fish']")));
        fishLink.click();
        System.out.println("Clicked on Fish category");
        
        
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("JPetStore"), 
            "Page title should contain JPetStore");
        System.out.println("✓ Assertion passed: Page title contains 'JPetStore'");
        
     WebElement categoryHeader = driver.findElement(By.xpath("//h2[contains(text(),'Fish')]"));
        Assert.assertTrue(categoryHeader.isDisplayed(), 
            "Fish category header should be displayed");
        System.out.println("✓ Assertion passed: Fish category header is displayed");
        
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("FISH"), 
            "URL should contain FISH category");
        System.out.println("✓ Assertion passed: URL contains 'FISH'");
    }

    @Test(priority = 2, description = "Select Angelfish product")
    public void testSelectAngelfishProduct() {
        System.out.println("\n--- Test 2: Select Angelfish Product ---");
        
        // Select Angelfish product
        WebElement productId = wait.until(ExpectedConditions.elementToBeClickable(
            By.linkText("FI-SW-01")));
        productId.click();
        System.out.println("Clicked on Angelfish product (FI-SW-01)");
        
        // Assert product page loaded
        WebElement productName = driver.findElement(
            By.xpath("//h2[contains(text(),'Angelfish')]"));
        Assert.assertTrue(productName.isDisplayed(), 
            "Angelfish product name should be displayed");
        System.out.println("✓ Assertion passed: Angelfish product name is displayed");
        
    }

    @Test(priority = 3, description = "Select specific fish item")
    public void testSelectFishItem() {
        System.out.println("\n--- Test 3: Select Fish Item ---");
        
      
        WebElement itemLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.linkText("EST-1")));
        itemLink.click();
        System.out.println("Clicked on item EST-1");
      
        WebElement itemDescription = driver.findElement(
            By.xpath("//td[contains(text(),'Large Angelfish')]"));
        Assert.assertTrue(itemDescription.isDisplayed(), 
            "Item description 'Large Angelfish' should be displayed");
        System.out.println("✓ Assertion passed: Item description is displayed");
        
       
        WebElement itemId = driver.findElement(
            By.xpath("//td/b[text()='Item ID:']/parent::td/following-sibling::td"));
        Assert.assertEquals(itemId.getText(), "EST-1", 
            "Item ID should be EST-1");
        System.out.println("✓ Assertion passed: Item ID is EST-1");
        
       
       
    }

    @Test(priority = 4, description = "Add fish to cart and verify")
    public void testAddFishToCart() {
        System.out.println("\n--- Test 4: Add Fish to Cart ---");
        
        
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(@class,'Button')]")));
        addToCartBtn.click();
        System.out.println("Clicked 'Add to Cart' button");
        
       
        WebElement cartItem = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//td[contains(text(),'EST-1')]")));
        Assert.assertTrue(cartItem.isDisplayed(), 
            "Fish item EST-1 should be present in cart");
        System.out.println("✓ Assertion passed: Item EST-1 is present in cart");
        
        
        WebElement fishInCart = driver.findElement(
            By.xpath("//td[contains(text(),'Large Angelfish')]"));
        Assert.assertTrue(fishInCart.isDisplayed(), 
            "Large Angelfish should be in the cart");
        System.out.println("✓ Assertion passed: 'Large Angelfish' is in the cart");
        
        
        WebElement quantity = driver.findElement(By.name("EST-1"));
        Assert.assertEquals(quantity.getAttribute("value"), "1", 
            "Initial quantity should be 1");
        System.out.println("✓ Assertion passed: Quantity is 1");
        
       
        WebElement inStock = driver.findElement(
            By.xpath("//td[contains(text(),'In Stock')]"));
        Assert.assertTrue(inStock.isDisplayed(), 
            "In Stock status should be displayed");
        System.out.println("✓ Assertion passed: In Stock status is displayed");
        
       
       
    }

    @AfterClass
    public void afterClass() {
       
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}