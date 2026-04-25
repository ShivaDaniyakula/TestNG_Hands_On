package WebDriver2;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtentionAtRunTime {

	public static void main(String[] args) {
		ChromeOptions Option=new ChromeOptions();
		File Ext=new File("D:\\Users\\SDaniyakula\\Downloads\\SelectorsHub.crx");
		Option.addExtensions(Ext);
		WebDriver driver=new ChromeDriver(Option);
		driver.get("https://Google.com");

	}

}
