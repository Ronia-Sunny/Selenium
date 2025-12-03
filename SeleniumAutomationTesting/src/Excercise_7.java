import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Excercise_7 {

    public static void main(String[] args) throws InterruptedException 
    {
        WebDriver driver = new EdgeDriver();
        driver.get("http://demowebshop.tricentis.com");
        WebElement product = driver.findElement(By.linkText("Build your own cheap computer"));
        product.click(); 
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button-72"));
        addToCartButton.click();
        WebElement shoppingCartLink = driver.findElement(By.xpath("//a[@class='ico-cart']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(shoppingCartLink).build().perform();
        Thread.sleep(2000);
        WebElement goToCartButton = driver.findElement(By.xpath("//input[@class='button-1 cart-button']"));
        goToCartButton.click();
        Thread.sleep(2000);
        driver.quit();
    }
}
