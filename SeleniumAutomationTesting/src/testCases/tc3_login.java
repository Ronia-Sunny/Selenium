package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pageObjectives.homePage;
import pageObjectives.loginPage;

public class tc3_login {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		homePage home = new homePage(driver);
		home.clickLogin();
		loginPage login = new loginPage(driver);
		login.enterUsername("admin");
		login.enterPassword("password");
		Thread.sleep(2000);
		driver.quit();
		
	}

}
