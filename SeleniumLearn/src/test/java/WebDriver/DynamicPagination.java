package WebDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPagination {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		WebElement sel=driver.findElement(By.xpath("//textarea[@name='q']"));
		sel.sendKeys("Selenium");
		sel.submit();
		Thread.sleep(30000);
		//driver.findElement(By.xpath("//ul[@role='listbox']//li//span")).getText();
		int pag=driver.findElements(By.xpath("//table[@role='presentation']//tr[@valign='top']//td")).size();
		List<WebElement> next=driver.findElements(By.xpath("//span[normalize-space()='Next']"));
		System.out.println("Size of page "+pag);
		
		for(int i=2;i<=pag;i++)
		{
			List<WebElement> out = driver.findElements(By.xpath("//table[@role='presentation']//tr[]//td["+i+"]"));
			System.out.println(out);
		}
		

	}

}
