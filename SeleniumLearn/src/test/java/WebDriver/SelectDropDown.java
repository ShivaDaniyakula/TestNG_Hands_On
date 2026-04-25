package WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectDropDown {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	WebElement user=driver.findElement(By.xpath("//input[@placeholder='Username']"));
	user.sendKeys("Admin"+Keys.TAB);
	WebElement psw=driver.findElement(By.name("password"));
	psw.sendKeys("admin123");
	driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
	driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill']")).click();
	driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-up-fill oxd-select-text--arrow']")).click();
	
		
	
	}

}
