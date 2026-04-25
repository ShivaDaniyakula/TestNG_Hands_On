package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import POM.LoginPage;

public class LoginTest {
	WebDriver driver;
  @BeforeClass
  public void setup()
  {
	   driver=new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
  }
  @Test
  public void TestLogin()
  {
	  LoginPage lp=new LoginPage(driver);
	  lp.SetUserName("Admin");
	  lp.SetUserPassword("Admin");
	  lp.SetLogin();
	  Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	    
  }
  @AfterClass
  void tearDown()
  {
	  driver.quit();
  }
}
