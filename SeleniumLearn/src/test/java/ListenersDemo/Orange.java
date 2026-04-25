package ListenersDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
@Listeners(ListenersDemo.MyListener.class)
public class Orange 
{
	WebDriver driver;
  @BeforeTest
  public void Setup() throws InterruptedException {
	  driver=new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/");
		  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	  Thread.sleep(3000);
  }
  @Test(priority=1)
  void TestLogo()
  {
	  Boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	  Assert.assertEquals(status, true);
  }
  @Test(priority=2)
  void TestAppUrl()
  {
	  Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/");
  }
  @Test(priority=3,dependsOnMethods={"TestAppUrl"})
  void TestHomePageTitle()
  {
	  Assert.assertEquals(driver.getTitle(), "OrangeHRM");
  }
  @AfterClass
  void Logout(){
	  driver.quit();
  }
}
