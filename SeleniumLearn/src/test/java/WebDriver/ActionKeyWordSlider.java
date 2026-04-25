package WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionKeyWordSlider {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		WebElement slider=driver.findElement(By.xpath("//div[@id='slider-range']"));
		Actions act=new Actions(driver);
		System.out.println("Locator"+slider.getLocation());
		Thread.sleep(3000);
		act.dragAndDropBy(slider,8,2611).perform();
		System.out.println("min slider location"+slider.getLocation());
		Thread.sleep(3000);
		act.dragAndDropBy(slider, -3, 261).build().perform();
		System.out.println("Max slider location"+slider.getLocation());
	}
}
