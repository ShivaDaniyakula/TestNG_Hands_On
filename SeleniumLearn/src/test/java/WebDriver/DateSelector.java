package WebDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DateSelector {
	int adu=1;
	int child=1;
	int Infant=1;
	String from="HYD - Hyderabad, India";
	String To="CIA - Rome, Italy";
	String Dec="December";
	int Ye=2026;
	int Day=27;
	@SuppressWarnings("unlikely-arg-type")
	public static void main(String[] args) throws InterruptedException {
		DateSelector passanger=new DateSelector();
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://dummyticket247.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.findElement(By.xpath("//div[@class='omg-custom-passenger-val']")).click();
		WebElement Adult=driver.findElement(By.xpath("//div[@class='box-input']//input[@type='number' and @id='passenger-adult-no']"));
		WebElement child=driver.findElement(By.xpath("//input[@id='passenger-child-no']"));
		WebElement Inf=driver.findElement(By.xpath("//input[@id='passenger-infant-no']"));
		Adult.clear();
		child.clear();
		Inf.clear();
		Adult.sendKeys(String.valueOf(passanger.adu));
		child.sendKeys(String.valueOf(passanger.child));
		Inf.sendKeys(String.valueOf(passanger.Infant));
		WebElement arrival=driver.findElement(By.xpath("//div[@id='field_1_4']//input[@type='text']"));
		WebElement departure=driver.findElement(By.xpath("//div[@id='field_1_3']//input[@id='input_1_3']"));
		arrival.sendKeys(passanger.from);
		departure.sendKeys(passanger.To);
		driver.findElement(By.xpath("//div[@id='field_1_5']//input[@name='input_5']")).click();
		WebElement PickMonth=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		
		Select PickerMonth=new Select(PickMonth);
		
		PickerMonth.selectByVisibleText(passanger.Dec);
		WebElement PickYear=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select PickerYear=new Select(PickYear);
		PickerYear.selectByVisibleText(String.valueOf(passanger.Ye));
		Thread.sleep(1000);
		List<WebElement> Da=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for(WebElement Days:Da)
		{
			if(Days.getText().equals(String.valueOf(passanger.Day)))
					{
						Days.click();
						break;
					}
		}
		
		driver.findElement(By.xpath("//button[@id='omg-btn-search-flights']")).click();
		Thread.sleep(9000);
		WebElement te=driver.findElement(By.xpath("(//div[contains(@class,'gform')])[15]//label[text()='Frist Name *']"));
		te.click();
		te.sendKeys("ser");
		//div[contains(@class,'ticket')])[15]//label[text()='Frist Name *']
		
		
		
		
	
		}

}
