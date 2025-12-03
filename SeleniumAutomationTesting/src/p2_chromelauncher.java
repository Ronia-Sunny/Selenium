import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p2_chromelauncher {

	public static void main(String[] args) 
	{
				WebDriver driver;
				driver = new ChromeDriver();
				String s;
				driver.get("http://www.google.co.in");
				s = driver.getTitle();
				System.out.println(s);
				driver.quit();
			}

		


	}


