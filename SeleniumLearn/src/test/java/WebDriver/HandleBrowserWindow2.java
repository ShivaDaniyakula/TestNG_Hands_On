package WebDriver;

import java.time.Duration;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindow2 {
	public static void main(String arg[])
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		driver.manage().window().maximize();
		//driver.get("https://www.google.com/");
		//driver.get("https://mail.google.com/mail");
						// Approach #1
		
		Set<String> WindowIDs=driver.getWindowHandles();
		List<String> windowList=new ArrayList(WindowIDs);
		/*
		String pa=windowList.get(0);
		String ch=windowList.get(1);
	//	String subch=windowList.get(2);
		driver.switchTo().window(pa);
		System.out.println("parent id: "+driver.getTitle());
		driver.switchTo().window(ch);
		System.out.println("child id: "+driver.getTitle());
		//driver.switchTo().window(subch);
		//System.out.println("sub child id: "+subch);
		
		*/
		for(String Wind:WindowIDs)
		{
			String title=driver.switchTo().window(Wind).getTitle();
			if(title.equals("OrangeHRM1"))
			{
				System.out.println(driver.getCurrentUrl());
			}
			else
			{
				System.out.println("wrong link");
			}
		}
		
	}
}
