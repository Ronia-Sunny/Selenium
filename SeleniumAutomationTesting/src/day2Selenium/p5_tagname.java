package day2Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class p5_tagname {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		List<WebElement> allimages = driver.findElements(By.tagName("img"));
		int total = allimages.size();
		System.out.println("Total images in the page are " + total);
		
		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		int totallinks = alllinks.size();
		System.out.println("Total links in the page are " + totallinks);
		
		driver.quit();
	}

}
