import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Excercise_2 {
    public static void main(String[] args) 
    {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.advantageonlineshopping.com");
        driver.findElement(By.id("speakersImg")).click();
        driver.findElement(By.linkText("HP Roar Wireless Speaker")).click();
        WebElement price = driver.findElement(By.cssSelector(".roboto-medium.ng-binding"));
        String actualPrice = price.getText();
        if (actualPrice.contains("$84.99")) {
            System.out.println("Price verification PASSED ");
        } 
        else 
        {
            System.out.println("Price verification FAILED");
        }
        driver.close();
    }
}
