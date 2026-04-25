package WebDriver2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollPage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));
		//sending Keys
		js.executeScript("arguments[0].setAttribute('value','Jhon')",inputbox);
		//clicking on element - alternative of click
		WebElement in=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", in);
	}
	

}
