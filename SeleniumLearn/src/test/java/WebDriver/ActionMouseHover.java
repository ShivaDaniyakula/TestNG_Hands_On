package WebDriver;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionMouseHover {
public static void main(String arg[])
{
	WebDriver driver=new ChromeDriver();
	driver.navigate().to("https://www.opencart.com/");
	driver.manage().window().maximize();
	WebElement Re=driver.findElement(By.xpath("//a[normalize-space()='Resources']"));
	WebElement cont=driver.findElement(By.xpath("//ul[@class='dropdown-menu']//a[normalize-space()='Contact Us']"));
	Actions reso=new Actions(driver);
	reso.moveToElement(Re).moveToElement(cont).build().perform();
	
	}
}
