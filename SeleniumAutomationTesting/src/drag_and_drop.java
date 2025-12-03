import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class drag_and_drop
{
	WebDriver driver;
	driver = new EdgeDriver();
    driver.get(
        "https://jqueryui.com/resources/demos/droppable/default.html");

    // Navigate to URL
    Thread.sleep(3000);
    
        Actions action = new Actions(driver);
        WebElement drag
            = driver.findElement(By.id("draggable"));
        WebElement drop
            = driver.findElement(By.id("droppable"));

        action.dragAndDrop(drag, drop)
            .build()
            .perform();

        Thread.sleep(3000);
   
    driver.close();
	// TODO Auto-generated method stub
}

}
