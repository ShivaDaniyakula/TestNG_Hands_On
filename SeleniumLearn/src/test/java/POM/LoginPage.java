package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	//Constructor
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	//Locators
	By txt_username_loc=By.xpath("//input[@placeholder='Username']");
	By txt_userpassword_loc=By.xpath("//input[@placeholder='Password']");
	By btn_login_loc=By.xpath("//button[normalize-space()='Login']");
	//Action Methods
	public void SetUserName(String user)
	{
		driver.findElement(txt_username_loc).sendKeys(user);
	}
	public void SetUserPassword(String pwd)
	{
		driver.findElement(txt_userpassword_loc).sendKeys(pwd);
	}
	public void SetLogin()
	{
		driver.findElement(btn_login_loc).click();
	}
	

}
