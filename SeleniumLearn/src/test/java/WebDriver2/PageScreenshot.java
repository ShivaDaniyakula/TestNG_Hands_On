package WebDriver2;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageScreenshot {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.orangehrm.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		TakesScreenshot ts=(TakesScreenshot)driver;
		//Capture full page
		/*
		File sourceFile=ts.getScreenshotAs(OutputType.FILE);
		File TargetFile=new File("N:\\Eclipse\\SeleniumLearn\\Screenshots\\orange.png");
		sourceFile.renameTo(TargetFile);
		*/
		
		/*
		//capture a image of specific section
		WebElement sec=driver.findElement(By.xpath("//nav[@class='navbar navbar-expand-lg navbar-light fixed-top']"));
		File Source=sec.getScreenshotAs(OutputType.FILE);
		File Target=new File(System.getProperty("user.dir")+"\\SeleniumLearn\\Screenshots\\org.png");
		Source.renameTo(Target);
		*/
		
	}

}
