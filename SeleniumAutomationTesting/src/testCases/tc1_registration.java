package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pageObjectives.homePage;
import pageObjectives.registrationPage;

public class tc1_registration 
{
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		homePage home = new homePage(driver);
		home.clickRegister();
		registrationPage register = new registrationPage(driver);
		register.enterFirstname("Sample fname");
		register.enterLastname("Sample lanme");
		Thread.sleep(2000);
		driver.quit();
	}

}
