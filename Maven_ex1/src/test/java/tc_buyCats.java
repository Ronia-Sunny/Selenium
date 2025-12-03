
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

public class tc_buyCats {
    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://petstore.octoperf.com/actions/Catalog.action";

    @BeforeClass
    public void setUp() {
        System.out.println("=== Setting up BuyCatsTest ===");
        
       
        WebDriver driver = new EdgeDriver();
       
       
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
       
        driver.get(BASE_URL);
        System.out.println("Navigated to JPetStore: " + BASE_URL);
    }

    @Test(priority = 1, description = "Verify Cats category page loads")
    public void testNavigateToCatsCategory() {
        System.out.println("\n--- Test 1: Navigate to Cats Category ---");
      
        WebElement catsLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//area[@alt='Cats']")));
        catsLink.click();
        System.out.println("Clicked on Cats category");
        
        // Assert Cats page is loaded - verify URL
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("CATS"), 
            "URL should contain CATS category");
        System.out.println("✓ Assertion passed: URL contains 'CATS'");
        
        // Verify Cats category header
        WebElement categoryHeader = driver.findElement(By.xpath("//h2[contains(text(),'Cats')]"));
        Assert.assertTrue(categoryHeader.isDisplayed(), 
            "Cats category header should be displayed");
        System.out.println("✓ Assertion passed: Cats category header is displayed");
        
        // Verify at least one cat product is available
        WebElement productTable = driver.findElement(By.xpath("//table"));
        Assert.assertTrue(productTable.isDisplayed(), 
            "Product table should be displayed");
        System.out.println("✓ Assertion passed: Product table is displayed");
        
        // Verify page title
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("JPetStore"), 
            "Page title should contain JPetStore");
        System.out.println("✓ Assertion passed: Page title contains 'JPetStore'");
    }

    @Test(priority = 2, description = "Select Manx cat product")
    public void testSelectManxProduct() {
        System.out.println("\n--- Test 2: Select Manx Cat Product ---");
        
        // Select Manx cat product
        WebElement productId = wait.until(ExpectedConditions.elementToBeClickable(
            By.linkText("FL-DSH-01")));
        productId.click();
        System.out.println("Clicked on Manx cat product (FL-DSH-01)");
        
        // Assert product page loaded
        WebElement productName = driver.findElement(
            By.xpath("//h2[contains(text(),'Manx')]"));
        Assert.assertTrue(productName.isDisplayed(), 
            "Manx product name should be displayed");
        System.out.println("✓ Assertion passed: Manx product name is displayed");
        
        // Verify product ID is correct
        WebElement productIdCell = driver.findElement(
            By.xpath("//td/b[text()='Product ID:']/parent::td/following-sibling::td"));
        Assert.assertEquals(productIdCell.getText(), "FL-DSH-01", 
            "Product ID should be FL-DSH-01");
        System.out.println("✓ Assertion passed: Product ID is FL-DSH-01");
        
        // Verify product description
        WebElement productDescription = driver.findElement(
            By.xpath("//td[contains(text(),'Great house cat')]"));
        Assert.assertTrue(productDescription.isDisplayed(), 
            "Product description should be displayed");
        System.out.println("✓ Assertion passed: Product description is displayed");
        
        // Verify items are listed
        WebElement itemsTable = driver.findElement(By.xpath("//table"));
        Assert.assertTrue(itemsTable.isDisplayed(), 
            "Items table should be displayed");
        System.out.println("✓ Assertion passed: Items table is displayed");
    }

    @Test(priority = 3, description = "Select specific cat item")
    public void testSelectCatItem() {
        System.out.println("\n--- Test 3: Select Cat Item ---");
        
        // Select item EST-14
        WebElement itemLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.linkText("EST-14")));
        itemLink.click();
        System.out.println("Clicked on item EST-14");
        
        // Assert item details page
        WebElement itemDescription = driver.findElement(
            By.xpath("//td[contains(text(),'Tailless')]"));
        Assert.assertTrue(itemDescription.isDisplayed(), 
            "Item description 'Tailless' should be displayed");
        System.out.println("✓ Assertion passed: Item description is displayed");
        
        // Verify Item ID
        WebElement itemId = driver.findElement(
            By.xpath("//td/b[text()='Item ID:']/parent::td/following-sibling::td"));
        Assert.assertEquals(itemId.getText(), "EST-14", 
            "Item ID should be EST-14");
        System.out.println("✓ Assertion passed: Item ID is EST-14");
        
        // Verify Product ID matches
        WebElement productIdOnItem = driver.findElement(
            By.xpath("//td/b[text()='Product ID:']/parent::td/following-sibling::td"));
        Assert.assertEquals(productIdOnItem.getText(), "FL-DSH-01", 
            "Product ID should match FL-DSH-01");
        System.out.println("✓ Assertion passed: Product ID on item page is FL-DSH-01");
        
        // Verify list price is displayed
        WebElement listPrice = driver.findElement(
            By.xpath("//td/b[contains(text(),'List Price:')]"));
        Assert.assertTrue(listPrice.isDisplayed(), 
            "List price should be displayed");
        System.out.println("✓ Assertion passed: List price is displayed");
        
        // Verify Add to Cart button exists
        WebElement addToCartBtn = driver.findElement(
            By.xpath("//a[contains(@class,'Button')]"));
        Assert.assertTrue(addToCartBtn.isDisplayed(), 
            "Add to Cart button should be displayed");
        System.out.println("✓ Assertion passed: Add to Cart button is displayed");
    }

    @Test(priority = 4, description = "Add cat to cart and verify")
    public void testAddCatToCart() {
        System.out.println("\n--- Test 4: Add Cat to Cart ---");
        
        // Add to cart
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(@class,'Button')]")));
        addToCartBtn.click();
        System.out.println("Clicked 'Add to Cart' button");
        
        // Assert item added to cart
        WebElement cartItem = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//td[contains(text(),'EST-14')]")));
        Assert.assertTrue(cartItem.isDisplayed(), 
            "Cat item EST-14 should be present in cart");
        System.out.println("✓ Assertion passed: Item EST-14 is present in cart");
        
        // Verify cart contains the cat description
        WebElement catInCart = driver.findElement(
            By.xpath("//td[contains(text(),'Tailless')]"));
        Assert.assertTrue(catInCart.isDisplayed(), 
            "Tailless Manx cat should be in the cart");
        System.out.println("✓ Assertion passed: 'Tailless' cat is in the cart");
        
        // Verify quantity is 1
        WebElement quantity = driver.findElement(By.name("EST-14"));
        Assert.assertEquals(quantity.getAttribute("value"), "1", 
            "Initial quantity should be 1");
        System.out.println("✓ Assertion passed: Quantity is 1");
        
        // Verify In Stock status
        WebElement inStock = driver.findElement(
            By.xpath("//td[contains(text(),'In Stock')]"));
        Assert.assertTrue(inStock.isDisplayed(), 
            "In Stock status should be displayed");
        System.out.println("✓ Assertion passed: In Stock status is displayed");
        
        // Verify subtotal is displayed
        WebElement subtotal = driver.findElement(
            By.xpath("//td[contains(text(),'Sub Total:')]"));
        Assert.assertTrue(subtotal.isDisplayed(), 
            "Subtotal should be displayed in cart");
        System.out.println("✓ Assertion passed: Subtotal is displayed");
        
        // Verify price is displayed in cart
        WebElement priceInCart = driver.findElement(
            By.xpath("//td[contains(text(),'$')]"));
        Assert.assertTrue(priceInCart.isDisplayed(), 
            "Price should be displayed in cart");
        System.out.println("✓ Assertion passed: Price is displayed in cart");
        
        // Verify Update Cart button exists
        WebElement updateCartBtn = driver.findElement(
            By.name("updateCartQuantities"));
        Assert.assertTrue(updateCartBtn.isDisplayed(), 
            "Update Cart button should be displayed");
        System.out.println("✓ Assertion passed: Update Cart button is displayed");
        
        System.out.println("\n=== BuyCatsTest completed successfully! ===");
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