package WebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabAndWindows {
	public static void main(String arg[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
				driver.switchTo().newWindow(WindowType.TAB);//swith to other tab of the window
		//move to new window
				//driver.switchTo().newWindow(WindowType.WINDOW);
				driver.get("https://www.google.com/");
		
	}

}
