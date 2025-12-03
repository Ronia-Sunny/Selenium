//in JpetStore Register Now page , ensure the Enable my  list not been selected by default
//print the no of values in the Fav category list box
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Excercise_8 {
    public static void main(String[] args) throws InterruptedException 
    {
        WebDriver driver = new EdgeDriver();
        driver.get("https://petstore.octoperf.com/actions/Account.action?newAccountForm=");
        WebElement enableMyList = driver.findElement(By.name("account.listOption"));
        if (!enableMyList.isSelected()) 
        {
            System.out.println("PASS");
        }
        else 
        {
            System.out.println("FAIL");
        }
        WebElement favCategory = driver.findElement(By.name("account.favouriteCategoryId"));
        Select favCategorySelect = new Select(favCategory);
        List<WebElement> options = favCategorySelect.getOptions();
        System.out.println("Number of values in Favorite Category list: " + options.size());
        Thread.sleep(2000);
        driver.quit();
    }
}
