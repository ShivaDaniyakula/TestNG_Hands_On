package WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWait {
	public static void  main(String arg[])
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://opensource-demo.orangehrmlive.com");
		WebElement el=driver.findElement(By.xpath("//input[@placeholder='Username']"));
				el.sendKeys("Admin");
		WebElement pw=driver.findElement(By.name("password"));
		pw.sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Admin']")).click();
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Leave']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Time']")).click();
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Recruitment']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='My Info']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Performance']")).click();
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Dashboard']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Directory']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Maintenance']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Cancel']")).click();
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Claim']")).click();
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Buzz']")).click();	
		driver.quit();
	}

}
