package WebDriver;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionMouseRightClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		WebElement right=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		Actions rightc=new Actions(driver);
		rightc.contextClick(right).build().perform();
		WebElement Edit=driver.findElement(By.xpath("//li[normalize-space()='Edit']"));
				//Actions Edits=new Actions(driver);
		rightc.contextClick(Edit).perform();
		Alert sw = driver.switchTo().alert();
		Thread.sleep(3000);
		sw.accept();
		Thread.sleep(3000);
		//Delete
		WebElement rightD=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		//Actions ri=new Actions(driver);
		rightc.contextClick(rightD).build().perform();
		WebElement Del=driver.findElement(By.xpath("//li[normalize-space()='Delete']"));
		Actions Delete=new Actions(driver);
		Delete.contextClick(Del).build().perform();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		

	}

}
