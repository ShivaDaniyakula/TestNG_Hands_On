package WebDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindow {
	public static void main(String arg[])
	{
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.navigate().to("https://www.google.com/");
		driver.navigate().to("https://mail.google.com/mail");
		//Navigate back
		driver.navigate().back();
		System.out.println("Print back URL:"+driver.getCurrentUrl());
		//Navigate Forward
		driver.navigate().forward();
		System.out.println("Print forward URL: "+driver.getCurrentUrl());
		//driver.navigate().refresh();
		// Approach #1
		Set<String> WindowIDs=driver.getWindowHandles();
		List<String> windowList=new ArrayList(WindowIDs);
		String parentid=windowList.get(0);
		String childid=windowList.get(1);
		String subchildid=windowList.get(2);
		//driver.switchTo().window(null);
		//System.out.println(null.getTitle());
		
	}
}
