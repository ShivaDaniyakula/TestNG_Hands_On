package WebDriver2;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {
	public static void main(String arg[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.atlassian.com/blog/statuspage/error-pages");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("how many links: "+links.size());
		int NoOfBrokenLinks=0;
		for(WebElement LinkElements:links)
		{
			String hrefValue=LinkElements.getAttribute("href");
			if(hrefValue==null || hrefValue.isEmpty())
			{
				System.out.println("href value is null or empty so not possible to check");
				continue;
			}
			//hit url to server
			try
			{
				URL LinkUrl=new URL(hrefValue); //converts href string values to links
				HttpURLConnection conn=(HttpURLConnection)LinkUrl.openConnection();//open connection to the server
				conn.connect(); //connect to the server and sent request to the server
				if(conn.getResponseCode()>=400)
				{
					System.out.println(hrefValue+": Broken Link");
									}
				else
				{
					System.out.println(hrefValue+": Not a Broken Link");
				}
					}
			catch(Exception e)
			{
				
			}
					}
		
		System.out.println("Number of broken links: "+NoOfBrokenLinks);
	}

}
