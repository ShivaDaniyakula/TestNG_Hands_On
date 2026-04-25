package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import org.testng.annotations.*;
 
public class PageFact {
	WebDriver driver;
	//Constructor
	PageFact(WebDriver driver)
	{
	this.driver=driver;
	PageFactory.initElements(driver, this); //Mandatory
	}
	//Locator
	@FindBy(how=How.XPATH,using="//input[@placeholder='Username']")
	WebElement tex_Username;
	@FindBy(xpath="//input[@placeholder='Password']")
		WebElement tex_UserPasw;
	@FindBy(xpath="//button[normalize-space()='Login'")
	WebElement button_login;
	@FindBy(tagName="a")
	List<WebElement>links;
	
	//Action
	public void SetUserName(String user)
	{
		tex_Username.sendKeys(user);
	}
	public void SetUserPasw(String pwd)
	{
		tex_UserPasw.sendKeys(pwd);
	}
	public void SetLogin()
	{
		button_login.click();
	}
 }
