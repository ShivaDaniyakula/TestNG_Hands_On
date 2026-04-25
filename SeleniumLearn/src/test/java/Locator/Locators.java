package Locator;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Locators {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.google.com");
	driver.manage().window().maximize();
	
	//name
		//driver.findElement(By.name("Search")).sendKeys("Mac");
	//id
	//boolean LogDisplayStatus=driver.findElement(By.id(null)).isDisplayed();
	//System.out.println(LogDisplayStatus);
	//Links
	//driver.findElements(By.className("gb_X"));
	List<WebElement> Links=driver.findElements(By.tagName("a"));
	System.out.println("total Links: "+Links.size());
	
	List<WebElement> Image=driver.findElements(By.tagName("img"));
	System.out.println("total Images: "+Image.size());
	driver.close();
	}

}
