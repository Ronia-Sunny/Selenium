

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import java.time.Duration;

public class tc_buyDogs {
    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://petstore.octoperf.com/actions/Catalog.action";

    @BeforeClass
    public void setUp() {
        System.out.println("=== Setting up BuyDogsTest ===");
        
        // Setup WebDriver using WebDriverManager
        WebDriver driver = new EdgeDriver();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        // Navigate to JPetStore
        driver.get(BASE_URL);
        System.out.println("Navigated to JPetStore: " + BASE_URL);
    }

    @Test(priority = 1, description = "Verify Dogs category page loads")
    public void testNavigateToDogsCategory() {
        System.out.println("\n--- Test 1: Navigate to Dogs Category ---");
        
        // Click on Dogs category
        WebElement dogsLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//area[@alt='Dogs']")));
        dogsLink.click();
        System.out.println("Clicked on Dogs category");
        
        // Assert Dogs page is loaded - verify URL
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("DOGS"), 
            "URL should contain DOGS category");
        System.out.println("✓ Assertion passed: URL contains 'DOGS'");
        
        // Verify Dogs category header
        WebElement categoryHeader = driver.findElement(By.xpath("//h2[contains(text(),'Dogs')]"));
        Assert.assertTrue(categoryHeader.isDisplayed(), 
            "Dogs category header should be displayed");
        System.out.println("✓ Assertion passed: Dogs category header is displayed");
        
        // Verify product table is displayed
        WebElement productTable = driver.findElement(By.xpath("//table"));
        Assert.assertTrue(productTable.isDisplayed(), 
            "Product table should be displayed");
        System.out.println("✓ Assertion passed: Product table is displayed");
    }

    @Test(priority = 2, description = "Select Bulldog product")
    public void testSelectBulldogProduct() {
        System.out.println("\n--- Test 2: Select Bulldog Product ---");
        
        // Select Bulldog product
        WebElement productId = wait.until(ExpectedConditions.elementToBeClickable(
            By.linkText("K9-BD-01")));
        productId.click();
        System.out.println("Clicked on Bulldog product (K9-BD-01)");
        
        // Assert product page loaded
        WebElement productName = driver.findElement(
            By.xpath("//h2[contains(text(),'Bulldog')]"));
        Assert.assertTrue(productName.isDisplayed(), 
            "Bulldog product name should be displayed");
        System.out.println("✓ Assertion passed: Bulldog product name is displayed");
        
        // Verify product ID is correct
        WebElement productIdCell = driver.findElement(
            By.xpath("//td/b[text()='Product ID:']/parent::td/following-sibling::td"));
        Assert.assertEquals(productIdCell.getText(), "K9-BD-01", 
            "Product ID should be K9-BD-01");
        System.out.println("✓ Assertion passed: Product ID is K9-BD-01");
        
        // Verify product description
        WebElement productDescription = driver.findElement(
            By.xpath("//td[contains(text(),'Friendly dog from England')]"));
        Assert.assertTrue(productDescription.isDisplayed(), 
            "Product description should be displayed");
        System.out.println("✓ Assertion passed: Product description is displayed");
    }

    @Test(priority = 3, description = "Select specific dog item")
    public void testSelectDogItem() {
        System.out.println("\n--- Test 3: Select Dog Item ---");
        
        // Select item EST-6
        WebElement itemLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.linkText("EST-6")));
        itemLink.click();
        System.out.println("Clicked on item EST-6");
        
        // Assert item details page
        WebElement itemDescription = driver.findElement(
            By.xpath("//td[contains(text(),'Male Adult Bulldog')]"));
        Assert.assertTrue(itemDescription.isDisplayed(), 
            "Item description 'Male Adult Bulldog' should be displayed");
        System.out.println("✓ Assertion passed: Item description is displayed");
        
        // Verify Item ID
        WebElement itemId = driver.findElement(
            By.xpath("//td/b[text()='Item ID:']/parent::td/following-sibling::td"));
        Assert.assertEquals(itemId.getText(), "EST-6", 
            "Item ID should be EST-6");
        System.out.println("✓ Assertion passed: Item ID is EST-6");
        
        // Verify list price is displayed
        WebElement listPrice = driver.findElement(
            By.xpath("//td/b[contains(text(),'List Price:')]"));
        Assert.assertTrue(listPrice.isDisplayed(), 
            "List price should be displayed");
        System.out.println("✓ Assertion passed: List price is displayed");
        
        // Verify Product ID matches
        WebElement productIdOnItem = driver.findElement(
            By.xpath("//td/b[text()='Product ID:']/parent::td/following-sibling::td"));
        Assert.assertEquals(productIdOnItem.getText(), "K9-BD-01", 
            "Product ID on item page should be K9-BD-01");
        System.out.println("✓ Assertion passed: Product ID on item page is K9-BD-01");
    }

    @Test(priority = 4, description = "Add dog to cart and verify")
    public void testAddDogToCart() {
        System.out.println("\n--- Test 4: Add Dog to Cart ---");
        
        // Add to cart
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(@class,'Button')]")));
        addToCartBtn.click();
        System.out.println("Clicked 'Add to Cart' button");
        
        // Assert item added to cart
        WebElement cartItem = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//td[contains(text(),'EST-6')]")));
        Assert.assertTrue(cartItem.isDisplayed(), 
            "Dog item EST-6 should be present in cart");
        System.out.println("✓ Assertion passed: Item EST-6 is present in cart");
        
        // Verify cart contains the dog description
        WebElement dogInCart = driver.findElement(
            By.xpath("//td[contains(text(),'Male Adult Bulldog')]"));
        Assert.assertTrue(dogInCart.isDisplayed(), 
            "Male Adult Bulldog should be in the cart");
        System.out.println("✓ Assertion passed: 'Male Adult Bulldog' is in the cart");
        
        // Verify quantity is 1
        WebElement quantity = driver.findElement(By.name("EST-6"));
        Assert.assertEquals(quantity.getAttribute("value"), "1", 
            "Initial quantity should be 1");
        System.out.println("✓ Assertion passed: Quantity is 1");
        
        // Verify In Stock status
        WebElement inStock = driver.findElement(
            By.xpath("//td[contains(text(),'In Stock')]"));
        Assert.assertTrue(inStock.isDisplayed(), 
            "In Stock status should be displayed");
        System.out.println("✓ Assertion passed: In Stock status is displayed");
        
        // Verify list price in cart
        WebElement priceInCart = driver.findElement(
            By.xpath("//td[contains(text(),'$')]"));
        Assert.assertTrue(priceInCart.isDisplayed(), 
            "Price should be displayed in cart");
        System.out.println("✓ Assertion passed: Price is displayed in cart");
        
        // Verify subtotal is displayed
        WebElement subtotal = driver.findElement(
            By.xpath("//td[contains(text(),'Sub Total:')]"));
        Assert.assertTrue(subtotal.isDisplayed(), 
            "Subtotal should be displayed in cart");
        System.out.println("✓ Assertion passed: Subtotal is displayed");
        
        System.out.println("\n=== BuyDogsTest completed successfully! ===");
    }

    @AfterClass
    public void tearDown() {
        // Close the browser
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}