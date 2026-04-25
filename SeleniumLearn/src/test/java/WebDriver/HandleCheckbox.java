package WebDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckbox {

	public static void main(String arg[])
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	driver.get("https://designsystem.digital.gov/components/checkbox/");
	List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='usa-checkbox__input' and @type='checkbox']"));
	for(int i=0;i<checkboxes.size();i++)
	{
		checkboxes.get(i).click();
	}
	
}
}
