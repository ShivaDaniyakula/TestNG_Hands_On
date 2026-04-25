package WebDriver2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptFileUpload {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//Single file upload
		
		/*
		 driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("D:\\Users\\SDaniyakula\\Desktop\\datasheet_request_Employer.json");
		 		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("datasheet_request_Employer.json"))
				{
				System.out.println("Uploaded file is correct");
				}
		else
		{
			System.out.println("Uploaded file is incorrect");
		}
*/

//Multiple file upload
		String file1="D:\\Users\\SDaniyakula\\Desktop\\datasheet_request_Employer.json";
		String file2="D:\\Users\\SDaniyakula\\Desktop\\Datasheet_Request_Employer1.json";
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		int ia=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		if(ia==2)
		{
			System.out.println("All files are uploaded");
		}
		else
		{
			System.out.println("All files are not uploaded");
		}
		
		//Validating files
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("datasheet_request_Employer.json")&&driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Datasheet_Request_Employer1.json"))
		{
			System.out.println("File name matching");
			
		}
		else
		{
			System.out.println("File name not matching");
		}
			
	}
}
		
		
