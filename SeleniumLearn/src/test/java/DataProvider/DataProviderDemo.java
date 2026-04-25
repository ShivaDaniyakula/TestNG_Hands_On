package DataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DataProviderDemo {
	WebDriver driver;
  @BeforeClass
  public void Setup() {
	  
	  driver=new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/");
	  driver.manage().window().maximize();
	  
  }
  @Test(dataProvider="be")
  void Login(String id, String password) throws InterruptedException
  {
	  driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(id);
	  driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
	  driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	  Thread.sleep(3000);
	  Boolean status=driver.findElement(By.xpath("//p[normalize-space()='My Actions']")).isDisplayed();
	  if(status==true)
	  {
		  driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
		  Assert.assertTrue(true); 
	  }
	  else
	  {
		  Assert.assertFalse(false);
	  }
  }
	  @AfterClass
	  	 void tearDown()
	  {
		  driver.close();
	  }
	  @DataProvider(name="be")
	  Object[][]loginData()
	  {
		  Object data[][]= {
				  {"abcd","ab1234"},
				  {"Jack","Jack@123"},
				  {"Admin","admin123"}
				  
		  };
		return data;
	  }
}
  

