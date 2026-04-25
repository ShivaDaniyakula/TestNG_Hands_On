package WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {
	public static void main(String arg[]) throws InterruptedException
	{
	WebDriver driver=new ChromeDriver();
	driver.navigate().to("https://text-compare.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("WELCOME");
	Actions act=new Actions(driver);
	act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
	Thread.sleep(3000);
	act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
	act.keyDown(Keys.TAB).keyUp(Keys.TAB);
	act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL);
}
}
