package WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		driver.manage().window().maximize();
		Actions Drag=new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		WebElement Washington=driver.findElement(By.xpath("//div[@id='box3']"));
		WebElement Rome=driver.findElement(By.xpath("//div[@id='box6']"));
		WebElement US=driver.findElement(By.xpath("//div[@id='box103']"));
		WebElement Italy=driver.findElement(By.xpath("//div[@id='box106']"));
		WebElement Context=driver.findElement(By.xpath("//div[@id='dropContent']"));
		Drag.dragAndDrop(Washington,US).perform(); // dragging to countries 
		Drag.dragAndDrop(Rome,Italy).build().perform();
		Thread.sleep(3000);
		Drag.dragAndDrop(Washington,Context).perform();//Dragging back washington back to original place
	}

}
