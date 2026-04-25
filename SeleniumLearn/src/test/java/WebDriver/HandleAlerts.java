package WebDriver;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {
	public static void main(String arg[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Alert Myalr=driver.switchTo().alert();
		System.out.println("capture JS alert: "+Myalr.getText());
		Thread.sleep(3000);
		Myalr.accept();
		//Alert with cancel button
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Alert ACB=driver.switchTo().alert(); 
		System.out.println("Capture JS Confirm: "+ACB.getText());
		Thread.sleep(3000);
		//ACB.accept();
		ACB.dismiss();
		//Alert with prompt text
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert APT=driver.switchTo().alert();
		APT.sendKeys("Welcome to JS promt");
		System.out.println("Capture JS prompt text: "+APT.getText());
		Thread.sleep(3000);
		APT.accept();
			
	}

}
