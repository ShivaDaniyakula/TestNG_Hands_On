package WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TableData {
	public static void main(String arg[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://blazedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		WebElement FromPort=driver.findElement(By.xpath("//select[@name='fromPort']"));
		FromPort.click();
		//System.out.println("show the size: "+FromPort.getSize());
		//System.out.println("show elements: "+FromPort.getText());
		Select dropdown=new Select(FromPort);
		dropdown.selectByVisibleText("Boston");
		WebElement Des=driver.findElement(By.xpath("//select[@name='toPort']"));
		Select Destination=new Select(Des);
		Destination.selectByVisibleText("Rome");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		 int row=driver.findElements(By.xpath("//table[@class='table']//th")).size();
		 //System.out.println(row);
		 int col=driver.findElements(By.tagName("th")).size();
		String ot=driver.findElement(By.xpath("//table[@class='table']//tr[1]//td[4]")).getText();
		//System.out.println(ot);
		
		for(int i=1;i<=row;i++)
		{
			for(int c=1;c<=col;c++)
			{
			String value=driver.findElement(By.xpath("//table[@class='table']//tr["+i+"]//td["+c+"]")).getText();
			System.out.print(value+"\t");
					}
			System.out.println();
									}
			}
}


